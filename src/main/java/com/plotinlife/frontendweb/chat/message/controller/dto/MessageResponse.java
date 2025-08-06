package com.plotinlife.frontendweb.chat.message.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class MessageResponse {
    private String roomId;
    private String sender;
    private String message;
    private LocalDateTime sendTime;
}
