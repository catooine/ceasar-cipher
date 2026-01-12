package com.catooine.ceasarcipher.file;

import com.catooine.ceasarcipher.exception.FileManagerException;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class FileManager implements AutoCloseable{
    BufferedReader reader;
    BufferedWriter writer;
    private final int MEMORY_USE = 124;
    char[] buffer = new char[MEMORY_USE];

    public Path createFile(String name, String path) {
        Path result;
        try {
            result = Files.createFile(Path.of(path).resolveSibling(name));
        } catch (IOException e) {
            throw new FileManagerException("Не удалось создать файл для записи.", e);
        }
        return result;
    }

    public char[] readFile(String path) {
        int readChars;

        try {
            if (reader == null) {
                reader = Files.newBufferedReader(Path.of(path), StandardCharsets.UTF_8);
            }

            readChars = reader.read(buffer);

            if (readChars == -1) {
                reader.close();
                reader = null;
                return new char[0];
            }
        } catch (IOException e) {
            throw new FileManagerException("Не удалось прочитать файл.", e);
        }

        if (readChars == MEMORY_USE) {
            return buffer;
        } else return Arrays.copyOf(buffer, readChars);
    }

    public void writeFile(char[] text, Path output) {
        try {
            if (writer == null) {
                writer = Files.newBufferedWriter(output);
            }
            writer.write(text);
        } catch (IOException e) {
            throw new FileManagerException("Не удалось записать в файл", e);
        }
    }

    public void endReading() {
        if (reader == null) return;
        try {
            reader.close();
            reader = null;
        } catch (IOException e) {
            throw new FileManagerException("Не удалось закрыть поток чтения.", e);
        }
    }

    public void endWriting() {
        if(writer == null) return;
        try {
            writer.close();
            writer = null;
        } catch (IOException e){
            throw new FileManagerException("Не удалось закрыть поток записи", e);
        }
    }

    @Override
    public void close(){
        endReading();
        endWriting();
    }
}
