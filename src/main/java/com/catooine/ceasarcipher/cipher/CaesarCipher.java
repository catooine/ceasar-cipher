package com.catooine.ceasarcipher.cipher;

import com.catooine.ceasarcipher.file.FileManager;
import java.nio.file.Path;

public class CaesarCipher {
    private CipherProcess process;

    public CaesarCipher() {
        process = new CipherProcess(new CipherAlphabet());
    }

    public void encrypt(String originalPath, String encryptedName, String keyString) {
        int key = Integer.parseInt(keyString);
        try (FileManager manager = new FileManager()) {
            Path output = manager.createFile(encryptedName, originalPath);
            char[] text;
            while ((text = manager.readFile(originalPath)).length > 0) {
                process.crypt(text, key);
                manager.writeFile(text, output);
            }
        }
    }

    public void decrypt(String originalPath, String decryptedName, String keyString) {
        int key = -Integer.parseInt(keyString);
        try (FileManager manager = new FileManager()) {
            Path output = manager.createFile(decryptedName, originalPath);
            char[] text;
            while ((text = manager.readFile(originalPath)).length > 0) {
                process.crypt(text, key);
                manager.writeFile(text, output);
            }
        }
    }
}

