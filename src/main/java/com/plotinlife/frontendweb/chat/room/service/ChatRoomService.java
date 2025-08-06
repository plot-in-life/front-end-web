package com.plotinlife.frontendweb.chat.room.service;

import com.plotinlife.frontendweb.chat.room.adapter.ChatRoomAdapter;
import com.plotinlife.frontendweb.chat.room.adapter.dto.PostChatRoomRequest;
import com.plotinlife.frontendweb.chat.room.adapter.dto.PostChatRoomResponse;
import com.plotinlife.frontendweb.chat.room.service.dto.ChatRoomDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatRoomService {

    private final ChatRoomAdapter chatRoomAdapter;

    public ChatRoomDto createChatRoom(String name) {
        PostChatRoomRequest request = new PostChatRoomRequest(name);

        PostChatRoomResponse response = chatRoomAdapter.postChatRoom(request);
        return new ChatRoomDto(response.getId(), response.getName());
    }

    public List<ChatRoomDto> findAll() {
        return chatRoomAdapter.getChatRooms().stream()
                .map(response -> new ChatRoomDto(response.getId(), response.getName()))
                .collect(Collectors.toList());
    }
}
