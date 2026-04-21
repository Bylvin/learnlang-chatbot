package com.bylvin.learnlangchatbot.config;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LLMConfig {
	@Bean
	ChatClient chatClient(ChatClient.Builder chatBuilder) {
		return chatBuilder
				.defaultAdvisors(new SafeGuardAdvisor(List.of("games")))
				.build();
	}
}
