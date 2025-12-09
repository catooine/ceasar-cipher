package com.catooine.ceasarcipher.cipher;

import com.catooine.ceasarcipher.file.FileManager;
import com.catooine.ceasarcipher.file.FileValidator;

import java.nio.file.Path;

public class CaesarCipher {
    private CipherProcess process;
    private FileManager manager;
    private FileValidator validator;

    public CaesarCipher() {
        process = new CipherProcess(new CipherAlphabet());
        manager = new FileManager();
        validator = new FileValidator();
    }

    public void encrypt(String originalPath, String encryptedName, String keyString) {
        validator.validateForReading(originalPath);
        validator.validateKey(keyString);
        validator.validateName(encryptedName);
        validator.validateForWriting(encryptedName, originalPath);
        int key = Integer.parseInt(keyString);
        Path output = manager.createFile(encryptedName, originalPath);
        try {
            char[] text;
            while ((text = manager.readFile(originalPath)).length > 0) {
                process.crypt(text, key);
                manager.writeFile(text, output);
            }
        } finally {
            manager.endReading();
            manager.endWriting();
        }
    }

    public void decrypt(String originalPath, String decryptedName, String keyString) {
        validator.validateForReading(originalPath);
        validator.validateKey(keyString);
        validator.validateName(decryptedName);
        validator.validateForWriting(decryptedName, originalPath);
        int key = -Integer.parseInt(keyString);
        Path output = manager.createFile(decryptedName, originalPath);
        try {
            char[] text;
            while ((text = manager.readFile(originalPath)).length > 0) {
                process.crypt(text, key);
                manager.writeFile(text, output);
            }
        } finally {
            manager.endReading();
            manager.endWriting();
        }
    }
}
