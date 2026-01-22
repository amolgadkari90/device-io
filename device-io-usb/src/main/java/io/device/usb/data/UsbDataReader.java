package io.device.usb.data;

import io.device.core.data.DataReader;
import io.device.core.model.DataFrame;

public class UsbDataReader implements DataReader {

    @Override
    public DataFrame read() {
        // TODO: Read bytes from USB device
        return new DataFrame(new byte[0]);
    }
}
