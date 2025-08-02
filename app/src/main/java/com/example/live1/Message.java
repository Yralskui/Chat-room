package com.example.live1;
public class Message {
    private String sender;
    private String content;

    public Message() { } // Пустой конструктор необходим для Firebase

    public Message(String sender, String content) {
        this.sender = sender;
        this.content = content;
    }

    public String getSender() {
        return sender;
    }

    public String getContent() {
        return content;
    }
}
