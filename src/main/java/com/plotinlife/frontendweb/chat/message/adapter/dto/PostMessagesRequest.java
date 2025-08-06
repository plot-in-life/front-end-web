package com.plotinlife.frontendweb.chat.message.adapter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PostMessagesRequest {
    private final String roomId;
    private final String sender;
    private final String message;
}
