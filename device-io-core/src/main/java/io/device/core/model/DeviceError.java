package io.device.core.model;

public class DeviceError {

    private final String message;
    private final Throwable cause;

    public DeviceError(String message, Throwable cause) {
        this.message = message;
        this.cause = cause;
    }

    public String getMessage() {
        return message;
    }

    public Throwable getCause() {
        return cause;
    }
}
