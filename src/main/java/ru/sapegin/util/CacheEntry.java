package ru.sapegin.util;

public class CacheEntry<V> {

    private final V value;

    private final Long timestamp;

    public CacheEntry(final V value, final Long timestamp) {
        this.value = value;
        this.timestamp = timestamp;
    }

    public V getValue() {
        return value;
    }

    public Long getTimestamp() {
        return timestamp;
    }
}
