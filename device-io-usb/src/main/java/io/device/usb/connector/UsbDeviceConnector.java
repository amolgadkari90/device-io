package io.device.usb.connector;

import io.device.core.connector.DeviceConnector;
import io.device.core.model.ConnectionConfig;
import io.device.core.model.DeviceInfo;
import io.device.core.model.DeviceStatus;

public class UsbDeviceConnector implements DeviceConnector {

    private DeviceStatus status = DeviceStatus.DISCONNECTED;

    @Override
    public DeviceInfo connect(ConnectionConfig config) {
        // TODO: USB connection logic
        status = DeviceStatus.CONNECTED;
        return new DeviceInfo("USB-UNKNOWN", "USB");
    }

    @Override
    public void disconnect() {
        status = DeviceStatus.DISCONNECTED;
    }

    @Override
    public DeviceStatus getStatus() {
        return status;
    }
}
