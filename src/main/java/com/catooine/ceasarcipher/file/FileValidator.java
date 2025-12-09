package com.catooine.ceasarcipher.file;

import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.Set;

public class FileValidator { // Некоторые валидации утеряли смысл после добавления JavaFX
    private final Set<String> FORBIDDEN_CHARACTERS = Set.of("<", ">", ":", "\"", "/", "\\", "|", "?", "*");
    private final Set<String> RESERVED_NAMES = Set.of("con", "prn", "aux", "nul",
            "com1", "com2", "com3", "com4", "com5", "com6", "com7", "com8", "com9",
            "lpt1", "lpt2", "lpt3", "lpt4", "lpt5", "lpt6", "lpt7", "lpt8", "lpt9");


    public void validateKey(String key) {
        if (key == null || key.isBlank()) {
            throw new RuntimeException("Введите ключ!");
        }

        if (!key.matches("\\d*")) {
            throw new RuntimeException("В ключ только цифры!");
        }
    }

    private Path validatePath(String path) { // К примеру FileChooser не может выдать неправильный путь, т.к. он указывает путь проводником
        if (path == null || path.isBlank()) {
            throw new RuntimeException("Не выбран файл!");
        }

        Path result;

        try {
            result = Path.of(path);
        } catch (InvalidPathException e) {
            throw new RuntimeException("Неправильный путь к файлу!", e);
        }
        return result;
    }


    public void validateName(String name) {
        if(name == null || name.isBlank()){
            throw new RuntimeException("Пустое имя!");
        }

        if (RESERVED_NAMES.contains(name.toLowerCase())) {
            throw new RuntimeException("Зарезервированные имена нежелательны!"); // Но позволяет создавать с расширением https://superuser.com/questions/1929654/why-can-i-create-a-file-with-a-name-containing-a-reserved-device-name-in-windows
        }

        for (String forbidden : FORBIDDEN_CHARACTERS) {
            if (name.contains(forbidden)) {
                throw new RuntimeException("Недопустимый символ в имени!");
            }
        }

        if (name.length() > 255) {
            throw new RuntimeException("Имя не должно быть длиннее 255 символов!");
        }
    }


    private Path validateSibling(Path originalPath, String sibling) {
        Path result;

        try {
            result = originalPath.resolveSibling(sibling);
        } catch (InvalidPathException e) {
            throw new RuntimeException("Неправильное имя нового файла!", e);
        }
        return result;
    }


    public void validateForReading(String path) { // FileChooser позволяет фильтровать то, что видно в проводнике
        Path filePath = validatePath(path).normalize();

        if (!filePath.isAbsolute()) {
            throw new RuntimeException("Необходимо указать полный путь!");
        }

        if (Files.notExists(filePath)) {
            throw new RuntimeException("Файл для чтения не найден!");
        }

        if (Files.isDirectory(filePath)) {
            throw new RuntimeException("Попытка чтения папки!");
        }

        if (!Files.isReadable(filePath)) {
            throw new RuntimeException("Нет прав на чтение файла!");
        }
    }


    public void validateForWriting(String name, String original) {
        Path originalPath = validatePath(original).normalize();
        Path newPath = validateSibling(originalPath, name).normalize();

        if (Files.exists(newPath)) {
            throw new RuntimeException("Файл с таким именем уже существует!");
        }
    }
}
