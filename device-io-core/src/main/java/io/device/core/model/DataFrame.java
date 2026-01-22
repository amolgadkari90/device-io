package io.device.core.model;

public class DataFrame {

    private final byte[] payload;
    private final long timestamp;

    public DataFrame(byte[] payload) {
        this.payload = payload;
        this.timestamp = System.currentTimeMillis();
    }

    public byte[] getPayload() {
        return payload;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
