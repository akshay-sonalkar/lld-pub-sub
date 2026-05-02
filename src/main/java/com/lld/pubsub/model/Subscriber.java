package com.lld.pubsub.model;

public interface Subscriber {
    void onMessage(Message message);
    String getSubscriberId();
}
