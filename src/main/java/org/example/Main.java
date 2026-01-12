package org.example;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Map;

public class Main {
    private static final Map<String, Encoder> ALGORITHMS = Map.of("rot", new RotCipher(), "vigenere", new VigenereCipher());

    void main(String[] args) {
        if (Arrays.stream(args).anyMatch(s -> s.equals("-h") || s.equals("--help"))) {
            System.out.format("Usage: %s [algorithm] encrypt/decrypt [key] [input_file]\n", args[1]);
            System.out.println("Algorithms:");
            for (var algorithm : ALGORITHMS.keySet()) {
                System.out.println(algorithm);
            }
            return;
        }
        if (args.length < 4) {
            System.err.println("Error: Not enough arguments provided.");
            return;
        }
        var algorithm = args[1];
        var encoder = ALGORITHMS.get(algorithm);
        if (encoder == null) {
            System.err.println("Error: Unknown algorithm: " + algorithm);
            return;
        }
        var action = args[2];
        boolean decrypt;
        switch (action) {
            case "encrypt":
                decrypt = false;
                break;
            case "decrypt":
                decrypt = true;
                break;
            default:
                System.err.println("Error: Unknown action: " + action);
                return;
        }
        var key = args[3];
        var file = args.length > 4 ? args[3] : null;
        var processor = decrypt ? encoder.decoder(key) : encoder.encoder(key);
        InputStream input = System.in;
        if (file != null) {
            try {
                input = new FileInputStream(file);
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
        // TODO: Chunk reads and writes
        byte[] data;
        try {
            data = input.readAllBytes();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        data = processor.process(data);
        System.out.writeBytes(data);
        try {
            input.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}