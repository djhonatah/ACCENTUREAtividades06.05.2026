package acc.br.GenAi.ui;

import acc.br.GenAi.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;

@Component
public class ChatUI implements CommandLineRunner {

    @Autowired
    private ChatService chatService;

    @Override
    public void run(String... args) {

        SwingUtilities.invokeLater(() -> {

            while (true) {

                String prompt = JOptionPane.showInputDialog(
                        null,
                        "Digite sua pergunta para a IA:",
                        "GenAI Chat",
                        JOptionPane.QUESTION_MESSAGE
                );

                if (prompt == null || prompt.trim().isEmpty()) {

                    int option = JOptionPane.showConfirmDialog(
                            null,
                            "Deseja sair?",
                            "Confirmar",
                            JOptionPane.YES_NO_OPTION
                    );

                    if (option == JOptionPane.YES_OPTION) {
                        System.exit(0);
                    }

                    continue;
                }

                String response = chatService.sendPromptAndSave(prompt);

                JOptionPane.showMessageDialog(
                        null,
                        response,
                        "Resposta da IA",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });
    }
}