package org.example;

import java.nio.charset.StandardCharsets;

class VigenereCipherDecoder implements ByteProcessor {
    private final byte[] key;
    private int offset = 0;

    public VigenereCipherDecoder(byte[] key) {
        this.key = key;
    }

    @Override
    public byte[] process(byte[] bytes) {
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = ByteUtil.modulo(bytes[i] - key[offset]);
            offset = (offset + 1) % key.length;
        }
        return bytes;
    }
}

class VigenereCipherEncoder implements ByteProcessor {
    private final byte[] key;
    private int offset = 0;

    public VigenereCipherEncoder(byte[] key) {
        this.key = key;
    }

    @Override
    public byte[] process(byte[] bytes) {
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] = ByteUtil.modulo(bytes[i] + key[offset]);
            offset = (offset + 1) % key.length;
        }
        return bytes;
    }
}

public class VigenereCipher implements Encoder {
    @Override
    public ByteProcessor encoder(String key) {
        return new VigenereCipherEncoder(key.getBytes(StandardCharsets.UTF_8));
    }
    @Override
    public ByteProcessor decoder(String key) {
        return new VigenereCipherDecoder(key.getBytes(StandardCharsets.UTF_8));
    }
}
