package com.lld.pubsub.model;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class Topic {
    private final String name;
    private final List<Subscriber> subscribers = new CopyOnWriteArrayList<>();
    private final List<Message> messageHistory = new ArrayList<>();

    public Topic(String name) { this.name = name; }

    public void subscribe(Subscriber sub) {
        subscribers.add(sub);
        System.out.println(sub.getSubscriberId() + " subscribed to [" + name + "]");
    }

    public void unsubscribe(Subscriber sub) {
        subscribers.remove(sub);
        System.out.println(sub.getSubscriberId() + " unsubscribed from [" + name + "]");
    }

    public void publish(Message message) {
        messageHistory.add(message);
        System.out.println("Publishing to [" + name + "]: " + message.getPayload());
        subscribers.forEach(sub -> {
            try {
                sub.onMessage(message);
            } catch (Exception e) {
                System.err.println("Error delivering to " + sub.getSubscriberId() + ": " + e.getMessage());
            }
        });
    }

    public String getName() { return name; }
    public int getSubscriberCount() { return subscribers.size(); }
    public List<Message> getMessageHistory() { return Collections.unmodifiableList(messageHistory); }
}
