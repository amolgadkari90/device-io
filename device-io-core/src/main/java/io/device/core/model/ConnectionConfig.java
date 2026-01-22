package io.device.core.model;

import java.util.Map;

public class ConnectionConfig {

    private final Map<String, Object> properties;

    public ConnectionConfig(Map<String, Object> properties) {
        this.properties = properties;
    }

    public Object get(String key) {
        return properties.get(key);
    }
}
