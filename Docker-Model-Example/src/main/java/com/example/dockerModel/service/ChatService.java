package com.example.dockerModel.service;

import com.example.dockerModel.tool.SimpleDateTimeTool;
import com.example.dockerModel.tool.WeatherTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class ChatService {
    private ChatClient chatClient;
    private WeatherTool weatherTool;
    public ChatService(ChatClient chatClient,  WeatherTool weatherTool) {
        this.chatClient = chatClient;
        this.weatherTool = weatherTool;
    }

    public String chat(String q) {
        System.out.println("Received query: " + q);
        return chatClient
                .prompt()
                .tools(new SimpleDateTimeTool(), weatherTool)
                .user(q)
                .call()
                .content();
    }
}
