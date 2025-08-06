package com.plotinlife.frontendweb.chat.message.service;

import com.plotinlife.frontendweb.chat.message.adapter.ChatMessageAdapter;
import com.plotinlife.frontendweb.chat.message.adapter.dto.GetMessagesRequest;
import com.plotinlife.frontendweb.chat.message.adapter.dto.PostMessagesRequest;
import com.plotinlife.frontendweb.chat.message.service.dto.ChatMessageDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatMessageService {

    private final ChatMessageAdapter chatMessageAdapter;

    public void save(String roomId, String sender, String message) {
        PostMessagesRequest request = new PostMessagesRequest(roomId, sender, message);
        chatMessageAdapter.postMessages(request);
    }

    public List<ChatMessageDto> findByRoomId(String roomId) {
        GetMessagesRequest request = new GetMessagesRequest(roomId);
        return chatMessageAdapter.getMessages(request).stream()
                .map(response -> new ChatMessageDto(response.getRoomId(), response.getSender(), response.getMessage(), response.getSendTime()))
                .collect(Collectors.toList());
    }
}
