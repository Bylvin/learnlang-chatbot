package com.bylvin.learnlangchatbot;

import java.util.Map;

import org.telegram.abilitybots.api.db.DBContext;
import org.telegram.abilitybots.api.sender.SilentSender;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;

import com.bylvin.learnlangchatbot.constant.StateStep;
import com.bylvin.learnlangchatbot.constant.UserState;
import com.bylvin.learnlangchatbot.service.LLMService;

public class ResponseHandler {
	private final SilentSender sender;
	private final Map<Long, UserState> chatStates;
	private final LLMService llmService;
	
	public ResponseHandler(SilentSender sender,
			DBContext db,
			LLMService llmService) {
		this.sender = sender;
		chatStates = db.getMap(StateStep.CHAT_STATES);
		this.llmService = llmService;
	}
	
	public boolean userIsActive(Long chatId) {
		return chatStates.containsKey(chatId);
	}
	
	public void mulaiPercakapan(long chatId) {
		SendMessage message = new SendMessage();
		message.setChatId(chatId);
		message.setText("Hi, mein Name ist Lukas Müller");
		message.enableMarkdownV2(false);
		sender.execute(message);
		chatStates.put(chatId, UserState.CHATTING);
	}
	
	public void membalasPesan(Long chatId, Message message) {
		SendMessage replyMessage = null;
		if (chatStates.get(chatId).equals(UserState.CHATTING)) {
			replyMessage = new SendMessage();
			replyMessage.setChatId(chatId);
			replyMessage.setText(llmService.replyChat(message.getText()));
			replyMessage.enableMarkdownV2(false);
			sender.execute(replyMessage);
		}
	}
}
