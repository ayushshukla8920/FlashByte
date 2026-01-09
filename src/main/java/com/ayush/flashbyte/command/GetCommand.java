package com.ayush.flashbyte.command;

import com.ayush.flashbyte.store.InMemoryStore;

public class GetCommand implements Command<CommandResult> {

    private final InMemoryStore store;
    private final String key;

    public GetCommand(InMemoryStore store, String key) {
        this.store = store;
        this.key = key;
    }

    @Override
    public CommandResult execute() {
        String value = store.get(key);
        if (value == null) {
            return new CommandResult(false, "Key not found", null);
        }
        return new CommandResult(true, "OK", value);
    }
}
