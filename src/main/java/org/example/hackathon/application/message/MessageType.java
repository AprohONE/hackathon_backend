package org.example.hackathon.application.message;

public enum MessageType {
    USER("Сообщение пользователя"),
    BOT("Сообщение бота"),
    ;
    private final String description;

    MessageType(String description) {
        this.description = description;
    }
    private String getDescription() {return description;}
}
