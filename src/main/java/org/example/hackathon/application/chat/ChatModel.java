package org.example.hackathon.application.chat;

import org.example.hackathon.application.message.MessageModel;

import java.util.ArrayList;
import java.util.List;

public class ChatModel {
    private String grade;
    private String category;
    private String type;
    private List<MessageModel> messages = new ArrayList<>();

    public ChatModel(String grade, String category, String type) {
        this.grade = grade;
        this.category = category;
        this.type = type;
    }

    public String getGrade() {
        return grade;
    }

    public String getType() {
        return type;
    }

    public String getCategory() {
        return category;
    }

    public List<MessageModel> getMessages() {
        return messages;
    }

    public void addMessage(MessageModel message) {
        messages.add(message);
    }
}
