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

    @PostMapping("/set")
    public ResponseEntity<?> set(@Valid @RequestBody SetRequest request) {
        CommandResult result = (CommandResult) executor.execute(
                commandFactory.createSetCommand(
                        request.getKey(),
                        request.getValue(),
                        request.getTtlMillis()
                )
        );
        return ResponseEntity.ok(result);
    }

    @GetMapping("/get/{key}")
    public ResponseEntity<?> get(@PathVariable String key) {
        CommandResult result = (CommandResult) executor.execute(
                commandFactory.createGetCommand(key)
        );
        if (!result.success()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/del/{key}")
    public ResponseEntity<?> delete(@PathVariable String key) {
        CommandResult result = (CommandResult) executor.execute(
                commandFactory.createDelCommand(key)
        );
        if (!result.success()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);
    }
}
