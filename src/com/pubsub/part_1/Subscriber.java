package com.pubsub.part_1;

public interface Subscriber<M extends Message<?>> {
    void onMessage(M message);
}
