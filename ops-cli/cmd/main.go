package main

import (
	"log"
	"ops-cli/internal/ui"

	tea "github.com/charmbracelet/bubbletea"
)

func main() {
	p := tea.NewProgram(ui.InitialModel())

	if _, err := p.Run(); err != nil {
		log.Fatalf("Erreur d'exécution : %v", err)
	}
}
