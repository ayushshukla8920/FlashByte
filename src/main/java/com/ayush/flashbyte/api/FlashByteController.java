package com.ayush.flashbyte.api;

import com.ayush.flashbyte.api.dto.SetRequest;
import com.ayush.flashbyte.command.*;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flashbyte")
public class FlashByteController {

    private final CommandExecutor executor;
    private final CommandFactory commandFactory;

    public FlashByteController(CommandExecutor executor, CommandFactory commandFactory) {
        this.executor = executor;
        this.commandFactory = commandFactory;
    }

    @PostMapping(value = "/set", consumes = "text/plain", produces = "text/plain")
    public ResponseEntity<String> set(@RequestBody String body) {

        // Expect format: key:value:ttl(optional)
        String[] parts = body.split(":");

        String key = parts[0];
        String value = parts[1];
        Long ttl = parts.length > 2 ? Long.parseLong(parts[2]) : -1L;

        CommandResult result = (CommandResult) executor.execute(
                commandFactory.createSetCommand(key, value, ttl));

        return ResponseEntity.ok("OK");
    }

    @GetMapping(value = "/get/{key}", produces = "text/plain")
    public ResponseEntity<String> get(@PathVariable String key) {

        CommandResult result = (CommandResult) executor.execute(
                commandFactory.createGetCommand(key));

        if (!result.success()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok((String) result.data());
    }

    @DeleteMapping("/del/{key}")
    public ResponseEntity<?> delete(@PathVariable String key) {
        CommandResult result = (CommandResult) executor.execute(
                commandFactory.createDelCommand(key));
        if (!result.success()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);
    }
}
