package com.plotinlife.frontendweb.chat.room.adapter;

import com.plotinlife.frontendweb.chat.room.adapter.dto.GetChatRoomResponse;
import com.plotinlife.frontendweb.chat.room.adapter.dto.PostChatRoomRequest;
import com.plotinlife.frontendweb.chat.room.adapter.dto.PostChatRoomResponse;

import java.util.List;

public interface ChatRoomAdapter {
    PostChatRoomResponse postChatRoom(PostChatRoomRequest request);
    List<GetChatRoomResponse> getChatRooms();
}
