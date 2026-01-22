package io.device.core.connector;

import io.device.core.model.ConnectionConfig;
import io.device.core.model.DeviceInfo;
import io.device.core.model.DeviceStatus;

public interface DeviceConnector {

    DeviceInfo connect(ConnectionConfig config);

    void disconnect();

    DeviceStatus getStatus();
}
