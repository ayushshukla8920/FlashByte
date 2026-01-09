package com.ayush.flashbyte.command;

import org.springframework.stereotype.Component;

@Component
public class CommandExecutor<R> {
    public R execute(Command<R> command) {
        return command.execute();
    }
}
