package com.plotinlife.frontendweb.chat.room.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.plotinlife.frontendweb.chat.room.service.ChatRoomService;
import com.plotinlife.frontendweb.chat.room.service.dto.ChatRoomDto;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ChatRoomController {

    private final ChatRoomService chatRoomService;

    @GetMapping("/rooms")
    public String getRooms(Model model) {
        List<ChatRoomDto> roomDtos = chatRoomService.findAll();
        model.addAttribute("rooms", roomDtos);
        return "rooms";
    }

    @PostMapping("/rooms")
    public String createChatRoom(@RequestParam("name") String name) {
        if (name == null || name.trim().isEmpty()) {
            // Handle error or redirect with a message
            return "redirect:/rooms?error=Room name cannot be empty";
        }
        chatRoomService.createChatRoom(name);
        return "redirect:/rooms";
    }
}
