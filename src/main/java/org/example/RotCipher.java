package org.example;

public class RotCipher implements Encoder {
    @Override
    public ByteProcessor encoder(String key) {
        return bytes -> shift(bytes, Byte.parseByte(key));
    }

    @Override
    public ByteProcessor decoder(String key) {
        return bytes -> shift(bytes, (byte) -Byte.parseByte(key));
    }


    /**
     * Encrypts or decrypts text using rotation cipher.
     * For decryption, make {@code shift} negative.
     *
     * @param data  plaintext/ciphertext
     * @param shift amount to shift by (positive = encryption, negative =
     *              decryption)
     * @return encrypted/decrypted text
     */
    static byte[] shift(byte[] data, byte shift) {
        for (int i = 0; i < data.length; i++) {
            data[i] = ByteUtil.modulo(data[i] + shift);
        }
        return data;
    }
}
