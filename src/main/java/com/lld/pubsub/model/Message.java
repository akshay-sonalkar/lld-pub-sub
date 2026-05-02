package com.lld.pubsub.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Message {
    private final String messageId;
    private final String topic;
    private final Object payload;
    private final String publisherId;
    private final LocalDateTime publishedAt;

    public Message(String topic, Object payload, String publisherId) {
        this.messageId = UUID.randomUUID().toString().substring(0,8).toUpperCase();
        this.topic=topic; this.payload=payload; this.publisherId=publisherId;
        this.publishedAt = LocalDateTime.now();
    }

    public String getMessageId() { return messageId; }
    public String getTopic() { return topic; }
    public Object getPayload() { return payload; }
    public String getPublisherId() { return publisherId; }
    public LocalDateTime getPublishedAt() { return publishedAt; }

    @Override public String toString() {
        return "Message[" + messageId + "] topic=" + topic + " payload=" + payload;
    }
}
