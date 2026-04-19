package com.bylvin.learnlangchatbot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SpringdocConfig {
	@Bean
	public OpenAPI learnlangChatbotOpenAPI() {
		return new OpenAPI()
				.info(new Info().title("Learnlang-chatbot")
						.description("Spring AI chatbot application for learning language (especially germany) that using Ollama LLM that integrate with telegram-bot")
						.version("v0.0.1-SNAPSHOT"))
				.externalDocs(new ExternalDocumentation()
						.description("Learnlang-chatbot repository")
						.url("https://github.com/Bylvin/learnlang-chatbot"));
	}
}
