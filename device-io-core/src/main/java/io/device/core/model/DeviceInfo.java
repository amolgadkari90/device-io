package io.device.core.model;

public class DeviceInfo {

    private final String deviceId;
    private final String deviceType;

    public DeviceInfo(String deviceId, String deviceType) {
        this.deviceId = deviceId;
        this.deviceType = deviceType;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public String getDeviceType() {
        return deviceType;
    }
}
