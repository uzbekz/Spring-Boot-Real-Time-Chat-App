package com.chatapp.demo.service.impl;

import com.chatapp.demo.model.ChatMessage;
import com.chatapp.demo.repository.ChatMessageRepository;
import com.chatapp.demo.service.ChatMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatMessageServiceImpl implements ChatMessageService {

    private final ChatMessageRepository repo;

    @Override
    public ChatMessage save(ChatMessage msg) {
        return repo.save(msg);
    }

    @Override
    public List<ChatMessage> getMessages(String roomId) {
        return repo.findByRoomId(roomId);
    }
}
