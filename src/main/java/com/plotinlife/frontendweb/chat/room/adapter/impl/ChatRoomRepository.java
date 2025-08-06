package com.plotinlife.frontendweb.chat.room.adapter.impl;

import com.plotinlife.frontendweb.chat.room.adapter.ChatRoomAdapter;
import com.plotinlife.frontendweb.chat.room.adapter.dto.GetChatRoomResponse;
import com.plotinlife.frontendweb.chat.room.adapter.dto.PostChatRoomRequest;
import com.plotinlife.frontendweb.chat.room.adapter.dto.PostChatRoomResponse;
import com.plotinlife.frontendweb.chat.room.domain.ChatRoom;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class ChatRoomRepository implements ChatRoomAdapter {
    private final ConcurrentHashMap<String, ChatRoom> chatRooms = new ConcurrentHashMap<>();

    @Override
    public PostChatRoomResponse postChatRoom(PostChatRoomRequest request) {
        ChatRoom chatRoom = new ChatRoom(request.getName());
        chatRoom.setId(UUID.randomUUID().toString());
        chatRooms.put(chatRoom.getId(), chatRoom);
        return new PostChatRoomResponse(chatRoom.getId(), chatRoom.getName());
    }

    @Override
    public List<GetChatRoomResponse> getChatRooms() {
        return chatRooms.values().stream()
                .map(room -> new GetChatRoomResponse(room.getId(), room.getName()))
                .collect(Collectors.toList());
    }
}
