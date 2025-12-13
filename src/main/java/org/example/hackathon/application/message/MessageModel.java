package org.example.hackathon.application.message;

public class MessageModel {
    private final MessageType type;
    private String content;

    public MessageModel(MessageType type, String content) {
        this.type = type;
        this.content = content;
    }

    public String getContent() {
        return content;
    }

    public MessageType getType() {
        return type;
    }
}
