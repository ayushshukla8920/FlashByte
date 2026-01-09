package com.ayush.flashbyte.command;

public record CommandResult(
        boolean success,
        String message,
        Object data
) {}
