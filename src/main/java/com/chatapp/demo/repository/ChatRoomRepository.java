package com.chatapp.demo.repository;

import com.chatapp.demo.model.ChatRoom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, Long> {
    ChatRoom findByUser1AndUser2(String user1, String user2);
}
