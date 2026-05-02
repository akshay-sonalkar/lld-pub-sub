package com.lld.pubsub;

import com.lld.pubsub.model.*;

public class Main {
    public static void main(String[] args) {
        Broker broker = Broker.getInstance();

        // Create typed subscribers
        Subscriber logger = new Subscriber() {
            public void onMessage(Message m) { System.out.println("  [LOGGER] " + m); }
            public String getSubscriberId() { return "logger-service"; }
        };

        Subscriber emailSvc = new Subscriber() {
            public void onMessage(Message m) { System.out.println("  [EMAIL-SVC] Sending email: " + m.getPayload()); }
            public String getSubscriberId() { return "email-service"; }
        };

        Subscriber analytics = new Subscriber() {
            public void onMessage(Message m) { System.out.println("  [ANALYTICS] Recording: " + m.getTopic() + " -> " + m.getPayload()); }
            public String getSubscriberId() { return "analytics-service"; }
        };

        // Subscribe
        broker.subscribe("user.registered", emailSvc);
        broker.subscribe("user.registered", logger);
        broker.subscribe("user.registered", analytics);
        broker.subscribe("order.placed", logger);
        broker.subscribe("order.placed", analytics);

        System.out.println("\n=== User Registration Event ===");
        broker.publish("auth-service", "user.registered", "user:akshay@email.com");

        System.out.println("\n=== Order Placed Event ===");
        broker.publish("order-service", "order.placed", "order:ORD-12345 Rs599");

        System.out.println("\n=== Email service unsubscribes ===");
        broker.unsubscribe("user.registered", emailSvc);

        System.out.println("\n=== Another Registration (email-svc no longer notified) ===");
        broker.publish("auth-service", "user.registered", "user:priya@email.com");

        System.out.println("\nTopic 'user.registered' subscribers: " +
            broker.getTopic("user.registered").map(Topic::getSubscriberCount).orElse(0));
    }
}
