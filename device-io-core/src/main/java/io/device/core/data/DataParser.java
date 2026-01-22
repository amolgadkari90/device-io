package io.device.core.data;

import io.device.core.model.DataFrame;

public interface DataParser<T> {

    T parse(DataFrame frame);
}
