package com.collegeassistant.backend.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.collegeassistant.backend.entity.ChatMessage;
import com.collegeassistant.backend.repository.ChatMessageRepository;

@Service
public class ChatService {

    private final ChatMessageRepository chatRepo;

    public ChatService(ChatMessageRepository chatRepo) {
        this.chatRepo = chatRepo;
    }

    public ChatMessage saveUserMessage(Long userId, String message) {
        ChatMessage msg = new ChatMessage();
        msg.setUserId(userId);
        msg.setRole("user");
        msg.setContent(message);
        msg.setTimestamp(LocalDateTime.now());
        return chatRepo.save(msg);
    }
}
