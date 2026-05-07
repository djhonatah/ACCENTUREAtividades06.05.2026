package acc.br.GenAi.service;

import acc.br.GenAi.model.InputOutput;
import acc.br.GenAi.repository.InputOutputRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class InputOutputService {

    private final ChatClient chatClient;
    private final InputOutputRepository repository;

    public InputOutputService(ChatClient.Builder builder,
                              InputOutputRepository repository) {
        this.chatClient = builder.build();
        this.repository = repository;
    }

    public String askAI(String question) {
        try {
            return chatClient.prompt()
                    .user("Responda de forma simples: " + question)
                    .call()
                    .content();

        } catch (Exception e) {
            try {
                return chatClient.prompt()
                        .user(question)
                        .call()
                        .content();
            } catch (Exception ex) {
                return "Erro ao gerar resposta: " + ex.getMessage();
            }
        }
    }

    public void save(String question, String answer) {
        InputOutput qa = new InputOutput();
        qa.setQuestion(question);
        qa.setAnswer(answer);
        repository.save(qa);
    }
}