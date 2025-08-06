package com.plotinlife.frontendweb.chat.message.adapter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class GetMessagesRequest {
    private final String roomId;
}
