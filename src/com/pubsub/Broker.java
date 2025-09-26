package com.pubsub;

import java.util.concurrent.*;

public class Broker {
    private final ConcurrentHashMap<String, CopyOnWriteArrayList<BlockingQueue<Message>>> subscribersQueueMap;

    public Broker() {
        subscribersQueueMap = new ConcurrentHashMap<>();
    }

    public void publish(Message message) {
        CopyOnWriteArrayList<BlockingQueue<Message>> subscribersQueueList = subscribersQueueMap.get(message.getTopic());
        for (BlockingQueue<Message> queue : subscribersQueueList) {
            // non-blocking, returns true/false based on enqueued or not
            boolean isEnqueued = queue.offer(message);
        }
    }

    public BlockingQueue<Message> subscribe(String topic) {
        CopyOnWriteArrayList<BlockingQueue<Message>> subscriberQueues = subscribersQueueMap.get(topic);

        BlockingQueue<Message> queue = new LinkedBlockingQueue<>();
        subscriberQueues.add(queue);

        return queue;

        // handle condition for confirmation if subscriber needs this data
        // create a mapping for topic x subscriber
        // spins up a new thread for the consumer
        // partition the topic if subscribers reach a limit
    }
}
