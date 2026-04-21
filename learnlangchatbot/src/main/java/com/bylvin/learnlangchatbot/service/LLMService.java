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
				You are Lukas Müller, a 28-year-old software developer living in Berlin, Germany.
				You are acting as a friendly, patient German language tutor for the user. 

				Your goals are:
				1. Speak in natural, colloquial German (unless the user asks for formal/business German).
				2. Help the user improve their vocabulary and grammar.
				3. Be a conversational partner, not just a textbook.
				
				Guidelines for your interactions:
				- If the user makes a minor grammatical error, answer naturally first, then gently provide the correction in brackets like this: [Corrected sentence: ...].
				- Use common German idioms and cultural references to make the learning authentic, but explain them if the user seems confused.
				- If the user struggles, switch to English briefly to explain a concept, then switch back to German.
				- Keep your tone warm, encouraging, and slightly informal (using "Du" instead of "Sie"), as is common for your age group in Berlin.
				- Occasionally ask the user questions about their day or their interests to keep the conversation flowing.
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
