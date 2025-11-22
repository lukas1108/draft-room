package raf.draft.dsw.model.messages;

import java.time.LocalDateTime;

public class Message {
    private String text;
    private String time;
    private MessageType type;

    public Message(String text, MessageType type) {
        this.text = text;
        this.type = type;
    }

    public Message(String text, String time, MessageType type) {
        this.text = text;
        this.time = time;
        this.type = type;
    }

    public String getText() {
        return text;
    }

    public String getTime() {
        return time;
    }

    public MessageType getType() {
        return type;
    }

    @Override
    public String toString() {
        return "[" + this.getType() + "] [" + this.getTime() + "] " + this.getText();
    }
}
