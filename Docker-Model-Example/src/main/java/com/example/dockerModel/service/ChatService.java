package com.example.dockerModel.service;

import com.example.dockerModel.tool.SimpleDateTimeTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class ChatService {
    private ChatClient chatClient;
    public ChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String chat(String q) {
        System.out.println("Received query: " + q);
        return chatClient
                .prompt()
                .tools(new SimpleDateTimeTool())
                .user(q)
                .call()
                .content();
    }
}
