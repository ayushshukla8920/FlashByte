package com.ayush.flashbyte.command;

import com.ayush.flashbyte.store.InMemoryStore;

public class SetCommand implements Command<CommandResult> {

    private final InMemoryStore store;
    private final String key;
    private final String value;
    private final long ttlMillis;

    public SetCommand(InMemoryStore store, String key, String value, long ttlMillis) {
        this.store = store;
        this.key = key;
        this.value = value;
        this.ttlMillis = ttlMillis;
    }

    @Override
    public CommandResult execute() {
        store.set(key, value, ttlMillis);
        return new CommandResult(true, "OK", null);
    }
}
