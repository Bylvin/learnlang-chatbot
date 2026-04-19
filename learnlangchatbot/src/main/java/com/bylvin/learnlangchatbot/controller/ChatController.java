package com.bylvin.learnlangchatbot.controller;

import java.util.Date;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bylvin.learnlangchatbot.dto.ApiResponse;
import com.bylvin.learnlangchatbot.dto.ChatRequest;
import com.bylvin.learnlangchatbot.service.LLMService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(value = "/v1/learnlang")
@Slf4j
public class ChatController {
	private LLMService llmService;
	
	public ChatController(LLMService llmService) {
		this.llmService = llmService;
	}

	@PostMapping(value = "/send-chat")
	public ResponseEntity<ApiResponse> sendChat(@RequestBody ChatRequest chatRequest) {
		log.info("Memulai kirim chat | " + new Date() );
		ApiResponse apiResponse;
		try {
			String replyChat = llmService.replyChat(chatRequest.getChatText());
			apiResponse = new ApiResponse(List.of(replyChat), "00", "SUCCESS");
			log.info("Berhasil mendapat reply | " + apiResponse.toString() + " | " + new Date() );
			return ResponseEntity.ok().body(apiResponse);
		} catch (Exception e) {
			apiResponse = new ApiResponse("99", "UNKNOWN ERROR", e.getMessage());
			log.info("Gagal mendapat reply | " + apiResponse.toString() + " | " + new Date() );
			return ResponseEntity.internalServerError().body(apiResponse);
		}
	}
}
