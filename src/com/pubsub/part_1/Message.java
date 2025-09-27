package com.pubsub.part_1;


public interface Message<P> {
    P getPayload();

    MetaData getMeta();
}
