package com.pubsub.part_1;

import java.time.LocalDateTime;

public class MetaData {
    private final LocalDateTime timestamp;

    public MetaData(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
