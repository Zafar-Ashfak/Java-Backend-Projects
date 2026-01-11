package com.smart.contact_manager.helper;

public class Message {
    private String content;
    private String contentType;

    public Message() {
    }

    public Message(String content, String contentType) {
        this.content = content;
        this.contentType = contentType;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    @Override
    public String toString() {
        return "Message{" +
                "content='" + content + '\'' +
                ", contentType='" + contentType + '\'' +
                '}';
    }
}
