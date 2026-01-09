package com.ayush.flashbyte.command;

import com.ayush.flashbyte.store.InMemoryStore;

public class DelCommand implements Command<CommandResult> {

    private final InMemoryStore store;
    private final String key;

    public DelCommand(InMemoryStore store, String key) {
        this.store = store;
        this.key = key;
    }

    @Override
    public CommandResult execute() {
        boolean deleted = store.delete(key);
        return new CommandResult(deleted, deleted ? "Deleted" : "Key not found", null);
    }
}
