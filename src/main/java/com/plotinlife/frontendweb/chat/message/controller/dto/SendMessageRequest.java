package com.plotinlife.frontendweb.chat.message.controller.dto;

import lombok.Data;

@Data
public class SendMessageRequest {
    private String sender;
    private String message;
}
