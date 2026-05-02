# LLD: Pub-Sub System

Decoupled message passing between publishers and subscribers via a central Broker.

## Key Classes
| Class | Responsibility |
|-------|---------------|
| `Broker` | Singleton — manages topics, routes publish/subscribe |
| `Topic` | Holds subscribers list, delivers messages, keeps history |
| `Message` | Payload wrapper with topic, publisher, timestamp |
| `Subscriber` | Interface: `onMessage(Message)` |

## Design Patterns
- **Observer** — `Topic` notifies all subscribed `Subscriber`s
- **Singleton** — `Broker` is the global message bus
- **Mediator** — `Broker` decouples publishers from subscribers

## Message Flow
```
Publisher
   │
   └──► Broker.publish(topic, payload)
             │
             └──► Topic.publish(message)
                       │
                       ├──► Subscriber1.onMessage()
                       ├──► Subscriber2.onMessage()
                       └──► Subscriber3.onMessage()
```

## How to Run
```bash
javac -d out $(find src -name "*.java")
java -cp out com.lld.pubsub.Main
```
