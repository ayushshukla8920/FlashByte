package com.ayush.flashbyte.api.dto;

import jakarta.validation.constraints.NotBlank;

public class SetRequest {

    @NotBlank
    private String key;

    @NotBlank
    private String value;

    private Long ttlMillis;

    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public Long getTtlMillis() { return ttlMillis; }
    public void setTtlMillis(Long ttlMillis) { this.ttlMillis = ttlMillis; }
}
