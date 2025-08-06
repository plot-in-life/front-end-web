package com.plotinlife.frontendweb.chat.room.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@Setter
@NoArgsConstructor
public class ChatRoom {
    private String id;
    private String name;
    private Set<String> memberIds;

    public ChatRoom(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.memberIds = ConcurrentHashMap.newKeySet();
    }
}
