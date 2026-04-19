package com.bylvin.learnlangchatbot.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ChatRequest {
	@JsonProperty(value = "chat_text")
	private String chatText;
}
