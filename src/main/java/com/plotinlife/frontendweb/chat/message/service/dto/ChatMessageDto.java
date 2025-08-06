package com.plotinlife.frontendweb.chat.message.service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@AllArgsConstructor
public class ChatMessageDto {
    private final String roomId;
    private final String sender;
    private final String message;
    private final LocalDateTime sendTime;
}
