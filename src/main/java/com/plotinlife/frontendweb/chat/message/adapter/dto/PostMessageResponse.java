package com.plotinlife.frontendweb.chat.message.adapter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class PostMessageResponse {
    private final String roomId;
    private final String sender;
    private final String message;
    private final LocalDateTime sendTime;
}
