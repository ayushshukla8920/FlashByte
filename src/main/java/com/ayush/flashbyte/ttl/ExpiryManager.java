package com.ayush.flashbyte.ttl;

import com.ayush.flashbyte.store.InMemoryStore;
import com.ayush.flashbyte.store.ValueEntry;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Iterator;
import java.util.Map;

@Component
public class ExpiryManager {

    private final InMemoryStore store;

    public ExpiryManager(InMemoryStore store) {
        this.store = store;
    }

    /**
     * Active expiration task
     * Runs every 5 seconds
     */
    @Scheduled(fixedRate = 5000)
    public void evictExpiredKeys() {

        Iterator<Map.Entry<String, ValueEntry>> iterator =
                store.getStore().entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<String, ValueEntry> entry = iterator.next();
            if (entry.getValue().isExpired()) {
                iterator.remove();
            }
        }
    }
}
