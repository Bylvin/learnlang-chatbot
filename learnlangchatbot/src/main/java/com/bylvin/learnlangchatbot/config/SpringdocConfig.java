package com.bylvin.learnlangchatbot.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class SpringdocConfig {
	@Bean
	public OpenAPI learnlangChatbotOpenAPI() {
		return new OpenAPI()
				.info(new Info()
						.title("Learnlang-chatbot")
						.description("Spring AI chatbot application for learning language (especially germany) that using Ollama LLM that integrate with telegram-bot")
						.version("v0.0.1-SNAPSHOT")
						.contact(new Contact()
								.name("Carolus Raditya")))
				.servers(List.of(new Server()
						.url("http://localhost:8001")
						.description("Localhost Server")))
				.externalDocs(new ExternalDocumentation()
						.description("Learnlang-chatbot repository")
						.url("https://github.com/Bylvin/learnlang-chatbot"));
	}
}
