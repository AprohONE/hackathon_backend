package org.example.hackathon.application.port;

import org.example.hackathon.application.chat.ChatModel;
import org.example.hackathon.application.message.MessageModel;

import java.util.List;

public interface ChatPort {
    String getKey(String grade, String category, String type);
    String clearHistory(String grade, String category, String type);
    ChatModel getOrCreateChat(String grade, String category, String type);
    List<MessageModel> getHistory(String grade, String category, String type);
    MessageModel sendToAI(String grade, String category, String type, String content);
}
