package com.chatapp.demo.service;

import com.chatapp.demo.model.ChatMessage;
import java.util.List;

public interface ChatMessageService {
    ChatMessage save(ChatMessage msg);
    List<ChatMessage> getMessages(String roomId);
}
