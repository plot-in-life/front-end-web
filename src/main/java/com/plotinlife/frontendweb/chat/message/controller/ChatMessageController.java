package com.plotinlife.frontendweb.chat.message.controller;

import com.plotinlife.frontendweb.chat.message.controller.dto.SendMessageRequest;
import com.plotinlife.frontendweb.chat.message.service.ChatMessageService;
import com.plotinlife.frontendweb.chat.message.service.dto.ChatMessageDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ChatMessageController {

    private final ChatMessageService chatMessageService;

    @GetMapping("/chat/room/{roomId}")
    public String getRoom(@PathVariable String roomId, Model model) {
        List<ChatMessageDto> messages = chatMessageService.findByRoomId(roomId);
        model.addAttribute("roomId", roomId);
        model.addAttribute("messages", messages);
        return "room";
    }

    @PostMapping("/chat/rooms/{roomId}/messages")
    public String sendMessage(@PathVariable String roomId, @RequestParam("content") String content) {
        // Assuming sender is current authenticated user, or you can add it to the form
        chatMessageService.save(roomId, "current_user", content); // Replace "current_user" with actual sender
        return "redirect:/chat/room/" + roomId;
    }
}
