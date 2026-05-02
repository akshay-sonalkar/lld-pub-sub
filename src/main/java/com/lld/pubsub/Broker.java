package com.lld.pubsub;

import com.lld.pubsub.model.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Broker {
    private static Broker instance;
    private final Map<String, Topic> topics = new ConcurrentHashMap<>();

    private Broker() {}

    public static synchronized Broker getInstance() {
        if (instance == null) instance = new Broker();
        return instance;
    }

    public Topic createTopic(String topicName) {
        topics.putIfAbsent(topicName, new Topic(topicName));
        return topics.get(topicName);
    }

    public void subscribe(String topicName, Subscriber subscriber) {
        getOrCreate(topicName).subscribe(subscriber);
    }

    public void unsubscribe(String topicName, Subscriber subscriber) {
        Topic t = topics.get(topicName);
        if (t != null) t.unsubscribe(subscriber);
    }

    public void publish(String publisherId, String topicName, Object payload) {
        Topic t = getOrCreate(topicName);
        t.publish(new Message(topicName, payload, publisherId));
    }

    public void publishToMultiple(String publisherId, List<String> topicNames, Object payload) {
        topicNames.forEach(t -> publish(publisherId, t, payload));
    }

    public Optional<Topic> getTopic(String topicName) { return Optional.ofNullable(topics.get(topicName)); }

    private Topic getOrCreate(String name) {
        topics.putIfAbsent(name, new Topic(name));
        return topics.get(name);
    }
}
