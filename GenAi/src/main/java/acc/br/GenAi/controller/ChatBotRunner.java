package acc.br.GenAi.controller;

import acc.br.GenAi.service.InputOutputService;
import org.springframework.stereotype.Component;

import javax.swing.JOptionPane;

@Component
public class ChatBotRunner {

    private final InputOutputService service;

    public ChatBotRunner(InputOutputService service) {
        this.service = service;
    }

    public void startChat() {

        while (true) {

            String question = JOptionPane.showInputDialog(
                    null,
                    "Digite sua pergunta (ou 'sair' para encerrar):"
            );

            if (question == null || question.equalsIgnoreCase("sair")) {
                JOptionPane.showMessageDialog(null, "Encerrando chatbot...");
                break;
            }

            if (question.isBlank()) {
                JOptionPane.showMessageDialog(null, "Pergunta vazia.");
                continue;
            }

            try {
                String answer = service.askAI(question);

                service.save(question, answer);

                JOptionPane.showMessageDialog(
                        null,
                        "Resposta:\n\n" + answer
                );

            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        "Erro: " + e.getMessage()
                );
            }
        }
    }
}