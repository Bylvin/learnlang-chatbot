package com.bylvin.learnlangchatbot.dto;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class ApiResponse {
	@JsonProperty(value = "data")
	private List<Object> data;
	@JsonProperty(value = "rc")
	private String responseCode;
	@JsonProperty(value = "rd")
	private String responseDescription;
	@JsonInclude(value = Include.NON_NULL)
	@JsonProperty(value = "error_msg")
	private String errorMessage;
	
	public ApiResponse(List<Object> objects, String rc, String rd) {
		this.data = objects;
		this.responseCode = rc;
		this.responseDescription = rd;
	}
	
	public ApiResponse(String rc, String rd, String error) {
		this.data = new ArrayList<>();
		this.responseCode = rc;
		this.responseDescription = rd;
		this.errorMessage = error;
	}
}
