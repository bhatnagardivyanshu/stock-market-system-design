package com.pubsub.part_1;

import com.pubsub.implementations.Subscriber;

import java.util.concurrent.ExecutorService;

public interface Channel<M extends Message<?>> {
    void publish(M message);

    void subscribe(Subscriber subscriber, ExecutorService executor);
}
