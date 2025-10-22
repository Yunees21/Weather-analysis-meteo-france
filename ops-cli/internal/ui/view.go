package ui

import (
	"fmt"
	"strings"

	"github.com/charmbracelet/lipgloss"
)

func (m Model) View() string {
	title := lipgloss.NewStyle().
		Foreground(lipgloss.Color("205")).
		Bold(true).
		Align(lipgloss.Left).
		Width(40).
		Render("🌦 METEO-SPHERE CLI")

	s := fmt.Sprintf("%s\n\n", title)

	for i, choice := range m.choices {
		cursor := "  "
		if m.cursor == i {
			cursor = ">"
		}
		s += fmt.Sprintf("%-2s %s\n", cursor, choice)
	}

	footer := lipgloss.NewStyle().
		Foreground(lipgloss.Color("241")).
		Render("\n↑/↓ pour naviguer • Entrée pour sélectionner • q pour quitter")

	return s + footer + "\n" + strings.Repeat("─", 50)
}
