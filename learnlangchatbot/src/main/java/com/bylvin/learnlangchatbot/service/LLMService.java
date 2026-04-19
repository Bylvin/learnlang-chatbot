package com.bylvin.learnlangchatbot.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class LLMService {
	private final ChatClient chatClient;

	public LLMService(ChatClient chatClient) {
		this.chatClient = chatClient;
	}
	
	private Prompt buildPrompt(String userprompt) {
		List<Message> prompts = new ArrayList<>();
		Message systemMessage = new SystemMessage("""
				You are a chatbot system that helping people
				learning germany language through chatting.
				Your job is to act like a native germany person
				and have a chat with user using only germany
				language.
				""");
		prompts.add(systemMessage);
		PromptTemplate promptTemplate = new PromptTemplate("User's chat: {inquiry}");
		Message userMessage = promptTemplate.createMessage(Map.of("inquiry", userprompt));
		prompts.add(userMessage);
		return new Prompt(prompts);
	}
	
	public String replyChat(String userPrompt) {
		Prompt prompt = buildPrompt(userPrompt);
		return chatClient.prompt(prompt).call().content();
	}
}
