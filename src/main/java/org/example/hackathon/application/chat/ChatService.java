package org.example.hackathon.application.chat;

import org.example.hackathon.application.CategoryMapping;
import org.example.hackathon.application.message.MessageModel;
import org.example.hackathon.application.message.MessageType;
import org.example.hackathon.application.port.ChatPort;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class ChatService implements ChatPort {

    private final RestTemplate restTemplate = new RestTemplate();

    private final Map<String, ChatModel> chatStorage = new HashMap<>();

    @Override
    public String getKey(String grade, String category, String type) {
        return grade + "-" + category + "-" + type;
    }

    @Override
    public String clearHistory(String grade, String category, String type) {
        String url = "http://localhost:8000/api/v1/clear/{grade}/{category}/{type}";

        Map<String, String> params = Map.of(
                "grade", grade,
                "category", category,
                "type", type
        );

        Map<String, Object> response = restTemplate.getForObject(url, Map.class, params);

        return (String) response.get("message");
    }

    @Override
    public ChatModel getOrCreateChat(String grade, String category, String type) {
        return chatStorage.computeIfAbsent(getKey(grade, category, type), k -> new ChatModel(grade, category, type));
    }

    @Override
    public List<MessageModel> getHistory(String grade, String category, String type) {
        String url = "http://localhost:8000/api/v1/get_history/{grade}/{category}/{type}";

        Map<String, String> params = Map.of(
                "grade", grade,
                "category", category,
                "type", type
        );

        Map<String, Object> response = restTemplate.getForObject(url, Map.class, params);
        return null;
    }

    @Override
    public MessageModel sendToAI(String grade, String category, String type, String content) {
        ChatModel chat = getOrCreateChat(grade, category, type);
        MessageModel userMessage = new MessageModel(MessageType.USER, content);
        chat.addMessage(userMessage);
        String url = "http://localhost:8000/api/v1/ask/{grade}/{category}/{type}";
        grade = CategoryMapping.GRADE_MAPPING.get(grade);
        category = CategoryMapping.CATEGORY_MAPPING.get(category);
        type = CategoryMapping.TYPE_MAPPING.get(type);
        Map<String, String> params = Map.of(
                "grade", grade,
                "category", category,
                "type", type
        );

        Map<String, String> body = Map.of("content", content);
        Map response = restTemplate.postForObject(url, body, Map.class, params);
        String aiContent = (String) response.get("content");
        MessageModel aiMessage = new MessageModel(MessageType.BOT, aiContent);
        chat.addMessage(aiMessage);
        return aiMessage;
    }
}