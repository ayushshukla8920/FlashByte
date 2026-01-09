package com.ayush.flashbyte.store;

import java.io.Serializable;

public class ValueEntry implements Serializable {

    private final String value;
    private final long expiryAt; // -1 means no expiry

    public ValueEntry(String value, long expiryAt) {
        this.value = value;
        this.expiryAt = expiryAt;
    }

    public String getValue() {
        return value;
    }

    public long getExpiryAt() {
        return expiryAt;
    }

    public boolean isExpired() {
        return expiryAt != -1 && System.currentTimeMillis() > expiryAt;
    }
}
