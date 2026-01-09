package com.ayush.flashbyte.command;

import com.ayush.flashbyte.store.InMemoryStore;
import org.springframework.stereotype.Component;

@Component
public class CommandFactory {
    private final InMemoryStore store;

    public CommandFactory(InMemoryStore store) {
        this.store = store;
    }

    public SetCommand createSetCommand(String key, String value, Long ttlMillis) {
        long ttl = ttlMillis != null ? ttlMillis : -1;
        return new SetCommand(store, key, value, ttl);
    }

    public GetCommand createGetCommand(String key) {
        return new GetCommand(store, key);
    }

    public DelCommand createDelCommand(String key) {
        return new DelCommand(store, key);
    }
}
