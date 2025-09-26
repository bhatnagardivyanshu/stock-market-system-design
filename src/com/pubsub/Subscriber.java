package com.pubsub;

import java.util.concurrent.BlockingQueue;

//interface Subscriber {
//    void onMessage(Message message);
//}

public class Subscriber {
    private final String topic;
    private final Broker broker;
    private BlockingQueue<Message> queue;

    public Subscriber(Broker broker, String topic) {
        this.broker = broker;
        this.topic = topic;
    }

    public void registerConsumer() {
        this.queue = this.broker.subscribe(this.topic);
        this.onMessage();
    }

    public void onMessage() {
        // start a thread that consumes messages from the class
    }
}
