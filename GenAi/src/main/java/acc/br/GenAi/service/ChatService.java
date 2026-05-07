package acc.br.GenAi.service;

import acc.br.GenAi.model.ChatHistory;
import acc.br.GenAi.repository.ChatHistoryRepository;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    @Autowired
    private ChatModel chatModel;

    @Autowired
    private ChatHistoryRepository chatHistoryRepository;

    public String sendPromptAndSave(String prompt) {
        // Envia o prompt para a IA
        String answer = chatModel.call(prompt);

        // Salva no banco de dados
        ChatHistory history = new ChatHistory(prompt, answer);
        chatHistoryRepository.save(history);

        return answer;
    }
}