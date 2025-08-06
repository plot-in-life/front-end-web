package com.plotinlife.frontendweb.chat.message.adapter;

import com.plotinlife.frontendweb.chat.message.adapter.dto.GetMessageResponse;
import com.plotinlife.frontendweb.chat.message.adapter.dto.GetMessagesRequest;
import com.plotinlife.frontendweb.chat.message.adapter.dto.PostMessagesRequest;
import com.plotinlife.frontendweb.chat.message.adapter.dto.PostMessageResponse;

import java.util.List;

public interface ChatMessageAdapter {
    PostMessageResponse postMessages(PostMessagesRequest request);
    List<GetMessageResponse> getMessages(GetMessagesRequest request);
}
