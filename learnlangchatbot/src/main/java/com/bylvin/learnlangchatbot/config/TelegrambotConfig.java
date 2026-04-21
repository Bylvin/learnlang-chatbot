package com.bylvin.learnlangchatbot.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.bots.DefaultBotOptions;

import com.bylvin.learnlangchatbot.LearnLangBot;
import com.bylvin.learnlangchatbot.service.LLMService;

@Configuration
public class TelegrambotConfig {
	@Value("${app.telegram.bot.username}")
	public String botUsername;
	@Value("${app.telegram.bot.token}")
	public String botToken;
	
	@Bean
	LearnLangBot learnLangBot(LLMService llmService) {
		DefaultBotOptions defaultOptions = new DefaultBotOptions();
		return new LearnLangBot(botToken, botUsername, defaultOptions, llmService);
	}
}
