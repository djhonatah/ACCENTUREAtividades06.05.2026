package acc.br.GenAi;

import acc.br.GenAi.controller.ChatBotRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GenAiApplication {

	public static void main(String[] args) {
		System.setProperty("java.awt.headless", "false");
		SpringApplication.run(GenAiApplication.class, args);
	}

	@Bean
	CommandLineRunner run(ChatBotRunner chatBotRunner) {
		return args -> {
			chatBotRunner.startChat();
		};
	}
}