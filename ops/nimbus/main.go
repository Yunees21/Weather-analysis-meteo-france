// Package main exposes a monitoring and orchestration server providing
// WebSocket and HTTP endpoints for real-time PostgreSQL metrics, system
// metrics, and Docker container management.
package main

import (
	"context"
	"log"
	"net/http"
	"nimbus/docker"
	"nimbus/metrics"
	"nimbus/postgres"
	"time"

	"github.com/gorilla/websocket"
	"github.com/labstack/echo/v4"
)

// upgrader defines the WebSocket upgrade policy used throughout the service.
// CheckOrigin is intentionally permissive to allow connections
var upgrader = websocket.Upgrader{
	CheckOrigin: func(r *http.Request) bool {
		return true
	},
}

// main initializes the monitoring server, configures all API routes,
// establishes shared clients (PostgreSQL, Docker) and starts the Echo HTTP server.
//
// Exposed functionality includes:
//   - Real-time PostgreSQL activity feed over WebSockets
//   - System metrics streaming
//   - Docker container state streaming
//   - HTTP endpoints for container lifecycle actions
func main() {
	e := echo.New()
	e.Static("/", "static")

	e.GET("/", func(c echo.Context) error {
		return c.File("static/index.html")
	})

	// ----------------- PostgreSQL connection -----------------

	go func() {
		for {
			if err := postgres.InitDB("postgres://admin:meteosphere2@localhost:5432/meteo-sphere"); err != nil {
				log.Println("PostgreSQL not ready, retrying in 5s:", err)
				time.Sleep(5 * time.Second)
				continue
			}
			log.Println("Connected to PostgreSQL!")
			break
		}
	}()

	// ----------------- Docker client -----------------
	dockerClient, err := docker.NewClientAPI()
	if err != nil {
		log.Fatalf("Failed to initialize Docker client: %v", err)
	}
	defer dockerClient.Close()

	// ----------------- PostgreSQL WebSocket Endpoints -----------------
	// These endpoints stream real-time PostgreSQL monitoring metrics.

	e.GET("/ws/db/active-connection", postgresWebSocket(postgres.GetActiveConnections))
	e.GET("/ws/db/blocking-locks", postgresWebSocket(postgres.GetBlockingLocks))
	e.GET("/ws/db/database-transactions", postgresWebSocket(postgres.GetDatabaseTransactions))
	e.GET("/ws/db/table-activity", postgresWebSocket(postgres.GetTableActivities))
	e.GET("/ws/db/index-activity", postgresWebSocket(postgres.GetIndexActivities))

	// ----------------- System Metrics WebSocket -----------------
	// /metrics WebSocket endpoint streams live system metrics
	// (CPU, memory, disk, processes) at a fixed interval.

	e.GET("/metrics", func(c echo.Context) error {
		ws, err := upgrader.Upgrade(c.Response(), c.Request(), nil)
		if err != nil {
			log.Println("WebSocket metrics error:", err)
			return err
		}
		defer ws.Close()

		for {
			systemMetrics, err := metrics.GetSystemMetrics()
			if err != nil {
				ws.WriteJSON(map[string]string{"error": err.Error()})
				time.Sleep(3 * time.Second)
				continue
			}

			if err := ws.WriteJSON(systemMetrics); err != nil {
				break
			}

			time.Sleep(1 * time.Second)
		}
		return nil
	})

	// ----------------- Docker WebSocket -----------------
	// /ws/docker/status streams Docker container states in real time.

	e.GET("/ws/docker/status", func(c echo.Context) error {
		ws, err := upgrader.Upgrade(c.Response(), c.Request(), nil)
		if err != nil {
			log.Println("WebSocket docker/status error:", err)
			return err
		}
		defer ws.Close()

		for {
			containersStatus, err := docker.GetContainersStatus(c.Request().Context(), dockerClient)
			if err != nil {
				ws.WriteJSON(map[string]string{"error": err.Error()})
				time.Sleep(3 * time.Second)
				continue
			}

			if err := ws.WriteJSON(map[string]interface{}{
				"containers": containersStatus,
				"count":      len(containersStatus),
			}); err != nil {
				break
			}

			time.Sleep(5 * time.Second)
		}
		return nil
	})

	// ----------------- Docker Management Endpoints -----------------
	// Provides HTTP interfaces for container lifecycle actions.

	e.POST("/restart", dockerAction(docker.RestartContainer, dockerClient))
	e.POST("/start", dockerAction(docker.StartContainer, dockerClient))
	e.POST("/stop", dockerAction(docker.StopContainer, dockerClient))

	// Returns the current status of all Docker containers
	e.GET("/status", func(c echo.Context) error {
		containersStatus, err := docker.GetContainersStatus(c.Request().Context(), dockerClient)
		if err != nil {
			return c.JSON(http.StatusInternalServerError, map[string]string{
				"error": err.Error(),
			})
		}
		return c.JSON(http.StatusOK, map[string]interface{}{
			"containers": containersStatus,
			"count":      len(containersStatus),
		})
	})

	log.Println("Server started on port 9812...")
	e.Logger.Fatal(e.Start(":9812"))
}

// postgresWebSocket creates a WebSocket handler that periodically executes the
// provided getter function and streams its output as JSON.
//
// The getter function must return a slice ([]T) representing PostgreSQL
// metrics: locks, transactions, table activity, index usage, etc.
//
// The handler terminates only when the WebSocket connection closes or
// serialization fails.
func postgresWebSocket[T any](getter func() ([]T, error)) echo.HandlerFunc {
	return func(c echo.Context) error {
		ws, err := upgrader.Upgrade(c.Response(), c.Request(), nil)
		if err != nil {
			log.Println("PostgreSQL WebSocket error:", err)
			return err
		}
		defer ws.Close()

		for {
			// Utilise la fonction IsConnected() exportée pour vérifier la connexion
			if !postgres.IsConnected() {
				ws.WriteJSON(map[string]string{"error": "PostgreSQL not connected"})
				time.Sleep(3 * time.Second)
				continue
			}

			data, err := getter()
			if err != nil {
				ws.WriteJSON(map[string]string{"error": err.Error()})
				time.Sleep(3 * time.Second)
				continue
			}

			if err := ws.WriteJSON(data); err != nil {
				break
			}

			time.Sleep(2 * time.Second)
		}
		return nil
	}
}

// dockerAction provides a reusable HTTP handler for Docker lifecycle
// operations such as starting, stopping, or restarting a container.
//
// Parameters:
//   - action: the Docker client function to invoke
//   - client: the shared Docker client instance
//
// Request:
//   - Form field "containerID" (required)
//
// Responses:
//   - 200 OK: operation succeeded
//   - 400 Bad Request: missing parameters
//   - 500 Internal Server Error: Docker client failure
func dockerAction(
	action func(ctx context.Context, client docker.Client, containerID string) error, client docker.Client) echo.HandlerFunc {
	return func(c echo.Context) error {
		containerID := c.FormValue("containerID")
		if containerID == "" {
			return c.JSON(http.StatusBadRequest, map[string]string{
				"error": "Missing required parameter: containerID",
			})
		}

		ctx := c.Request().Context()

		if err := action(ctx, client, containerID); err != nil {
			return c.JSON(http.StatusInternalServerError, map[string]string{
				"error": err.Error(),
			})
		}

		return c.JSON(http.StatusOK, map[string]string{
			"message":     "Operation completed successfully",
			"containerID": containerID,
		})
	}
}
