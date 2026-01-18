package ru.sapegin.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.sapegin.config.CachedProperties;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class CacheStorage<K, V> {

    private final CachedProperties properties;

    private final Map<K, CacheEntry<V>> storage = new ConcurrentHashMap<>();

    @Autowired
    public CacheStorage(CachedProperties properties) {
        this.properties = properties;
    }

    public V get(K key) {
        var cacheEntry = storage.get(key);
        if (cacheEntry == null) {
            return null;
        }

        var currentTime = System.currentTimeMillis();
        var entryTime = cacheEntry.getTimestamp();
        if(currentTime - entryTime > properties.getTimeLimit()) {
            storage.remove(key);
            return null;
        }

        return cacheEntry.getValue();
    }

    public void put(K key, CacheEntry<V> value) {
        storage.put(key, value);
    }
}