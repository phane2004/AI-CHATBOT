package com.collegeassistant.backend.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.collegeassistant.backend.entity.ChatMessage;
import com.collegeassistant.backend.repository.ChatMessageRepository;
import com.collegeassistant.backend.service.AIService;
import com.collegeassistant.backend.service.ChatService;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:3000")
public class ChatController {

    private final ChatService chatService;
    private final AIService aiService;


    public ChatController(ChatService chatService, AIService aiService) {
        this.chatService = chatService;
        this.aiService = aiService;
    }

    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, Object> payload) {

        Long userId = Long.valueOf(payload.get("userId").toString());
        String message = payload.get("message").toString();

        chatService.saveUserMessage(userId, message);

        String aiReply = aiService.askAI(message);

        chatService.saveUserMessage(userId, aiReply);

        return Map.of("reply", aiReply);
    }
    @Autowired
    private ChatMessageRepository chatMessageRepository;

    @GetMapping("/history/{userId}")
    public List<ChatMessage> getHistory(@PathVariable Long userId) {
        return chatMessageRepository.findByUserIdOrderByTimestampAsc(userId);
    }


}

