package org.example;

public interface Encoder {
    ByteProcessor encoder(String key);
    ByteProcessor decoder(String key);
}
