package com.ayush.flashbyte.store;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryStore {
    private final ConcurrentHashMap<String, ValueEntry> store = new ConcurrentHashMap<>();
    public void set(String key, String value, long ttlMillis) {
        long expiryAt = ttlMillis > 0
                ? System.currentTimeMillis() + ttlMillis
                : -1;

        store.put(key, new ValueEntry(value, expiryAt));
    }
    public String get(String key) {
        long start = System.nanoTime();
        
        ValueEntry entry = store.get(key);
        long end = System.nanoTime();
        System.out.println("Store time: " + (end - start) / 1000 + " µs");
        if (entry == null) {
            return null;
        }
        if (entry.isExpired()) {
            store.remove(key);
            return null;
        }

        return entry.getValue();
    }

    /**
     * DEL key
     */
    public boolean delete(String key) {
        return store.remove(key) != null;
    }

    /**
     * EXISTS key
     */
    public boolean exists(String key) {
        ValueEntry entry = store.get(key);
        if (entry == null)
            return false;

        if (entry.isExpired()) {
            store.remove(key);
            return false;
        }
        return true;
    }

    /**
     * TTL key (milliseconds)
     */
    public long ttl(String key) {
        ValueEntry entry = store.get(key);
        if (entry == null || entry.isExpired()) {
            store.remove(key);
            return -2; // Redis semantics: key does not exist
        }
        if (entry.getExpiryAt() == -1) {
            return -1; // no expiry
        }
        return entry.getExpiryAt() - System.currentTimeMillis();
    }

    /**
     * For background eviction & metrics
     */
    public Map<String, ValueEntry> getStore() {
        return store;
    }
}
