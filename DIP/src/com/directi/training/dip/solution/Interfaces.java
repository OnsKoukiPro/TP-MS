package com.directi.training.dip.exercise;

import java.io.IOException;

public interface Reader {
    String read() throws IOException;
}

public interface Writer {
    void write(String encodedData) throws IOException;
}
