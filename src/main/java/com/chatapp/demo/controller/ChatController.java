package com.chatapp.demo.controller;

import com.chatapp.demo.model.ChatMessage;
import com.chatapp.demo.service.ChatMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final ChatMessageService messageService;

    @MessageMapping("/send")             // /app/send
    @SendTo("/topic/messages")           // broadcast to /topic/messages
    public ChatMessage send(ChatMessage message) {
        messageService.save(message);
        return message;
    }
}
