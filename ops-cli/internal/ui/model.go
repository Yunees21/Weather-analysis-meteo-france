package ui

import (
	tea "github.com/charmbracelet/bubbletea"
)

type Model struct {
	cursor  int
	choices []string
}

func InitialModel() Model {
	return Model{
		choices: []string{
			"Monitoring",
			"Logs",
			"Services",
			"Quitter",
		},
	}
}

func (model Model) Init() tea.Cmd {
	return nil
}

func (model Model) Update(msg tea.Msg) (tea.Model, tea.Cmd) {
	switch msg := msg.(type) {
	case tea.KeyMsg:
		switch msg.String() {
		case "ctrl+c", "q":
			return model, tea.Quit
		case "up", "k":
			if model.cursor > 0 {
				model.cursor--
			}
		case "down", "j":
			if model.cursor < len(model.choices)-1 {
				model.cursor++
			}
		case "enter", " ":

			if model.choices[model.cursor] == "Quitter" {
				return model, tea.Quit
			}
		}
	}
	return model, nil
}
