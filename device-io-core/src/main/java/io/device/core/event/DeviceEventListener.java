package io.device.core.event;

import io.device.core.model.DeviceError;
import io.device.core.model.DeviceInfo;

public interface DeviceEventListener {

    void onConnect(DeviceInfo info);

    void onDisconnect(DeviceInfo info);

    void onError(DeviceError error);
}
