package com.plotinlife.frontendweb.chat.room.adapter.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateChatRoomCommand {
    private final String id;
    private final String name;
}
