package org.example;

public class ByteUtil {
    public static byte modulo(int v) {
        if (v > 127) {
            return (byte) (v - 256);
        }
        else if (v < -128) {
            return (byte) (v + 256);
        }
        return (byte) v;
    }
}
