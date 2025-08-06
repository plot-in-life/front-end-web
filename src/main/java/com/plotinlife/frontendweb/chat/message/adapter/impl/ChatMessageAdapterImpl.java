package com.plotinlife.frontendweb.chat.message.adapter.impl;

import com.plotinlife.frontendweb.chat.message.adapter.ChatMessageAdapter;
import com.plotinlife.frontendweb.chat.message.adapter.dto.GetMessageResponse;
import com.plotinlife.frontendweb.chat.message.adapter.dto.GetMessagesRequest;
import com.plotinlife.frontendweb.chat.message.adapter.dto.PostMessagesRequest;
import com.plotinlife.frontendweb.chat.message.adapter.dto.PostMessageResponse;
import com.plotinlife.frontendweb.chat.message.domain.ChatMessage;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class ChatMessageAdapterImpl implements ChatMessageAdapter {

    private final Map<String, List<ChatMessage>> messagesByRoomId = new ConcurrentHashMap<>();

    @Override
    public PostMessageResponse postMessages(PostMessagesRequest request) {
        ChatMessage message = new ChatMessage();
        message.setRoomId(request.getRoomId());
        message.setSender(request.getSender());
        message.setMessage(request.getMessage());
        message.setSendTime(LocalDateTime.now());
        messagesByRoomId.computeIfAbsent(message.getRoomId(), k -> new ArrayList<>()).add(message);
        return new PostMessageResponse(message.getRoomId(), message.getSender(), message.getMessage(), message.getSendTime());
    }

    @Override
    public List<GetMessageResponse> getMessages(GetMessagesRequest request) {
        return messagesByRoomId.getOrDefault(request.getRoomId(), new ArrayList<>()).stream()
                .map(msg -> new GetMessageResponse(msg.getRoomId(), msg.getSender(), msg.getMessage(), msg.getSendTime()))
                .collect(Collectors.toList());
    }
}
