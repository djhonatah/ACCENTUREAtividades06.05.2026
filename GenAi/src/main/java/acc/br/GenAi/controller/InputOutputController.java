package acc.br.GenAi.controller;

import acc.br.GenAi.service.InputOutputService;
import org.springframework.stereotype.Controller;

import javax.swing.JOptionPane;

@Controller
public class InputOutputController {

    private final InputOutputService service;

    public InputOutputController(InputOutputService service) {
        this.service = service;
    }

    public void askAndSave() {
        try {
            String question = JOptionPane.showInputDialog(null, "Digite uma pergunta:");
            if (question != null && !question.isEmpty()) {
                String answer = JOptionPane.showInputDialog(null, "Digite uma resposta:");
                if (answer != null && !answer.isEmpty()) {
                    service.save(question, answer);
                    JOptionPane.showMessageDialog(null, "Pergunta e resposta salvas com sucesso!");
                } else {
                    JOptionPane.showMessageDialog(null, "Resposta não fornecida.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Pergunta não fornecida.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERRO! Erro ao executar: " + e.getMessage());
        }
    }
}