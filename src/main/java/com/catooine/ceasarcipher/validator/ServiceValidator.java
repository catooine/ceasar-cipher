package com.catooine.ceasarcipher.validator;

import com.catooine.ceasarcipher.exception.ServiceException;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;

public class ServiceValidator {
    private final Set<String> FORBIDDEN_CHARACTERS = Set.of("<", ">", ":", "\"", "/", "\\", "|", "?", "*");
    private final Set<String> RESERVED_NAMES = Set.of("con", "prn", "aux", "nul",
            "com1", "com2", "com3", "com4", "com5", "com6", "com7", "com8", "com9",
            "lpt1", "lpt2", "lpt3", "lpt4", "lpt5", "lpt6", "lpt7", "lpt8", "lpt9");

    public void validateName(String name, String pathString){
        if (RESERVED_NAMES.contains(name.toLowerCase())) {
            throw new ServiceException("Зарезервированные имена нежелательны!");
        }

        for (String forbidden : FORBIDDEN_CHARACTERS) {
            if (name.contains(forbidden)) {
                System.out.println(name);
                throw new ServiceException("Недопустимый символ в имени!");
            }
        }

        if(!name.toString().endsWith(".txt")){
            throw new ServiceException("Будет создан не текстовый файл!");
        }

        if (name.length() > 255) {
            throw new ServiceException("Имя не должно быть длиннее 255 символов!");
        }

        if (Files.exists(Path.of(pathString).resolveSibling(name))){
            throw new ServiceException("Файл с таким именем уже существует!");
        }
    }

    public void validatePath(String pathString){
        Path path = Path.of(pathString);

        if(!Files.exists(path)){
            throw new ServiceException("Выбранный файл более не существует!");
        }

        if(!path.toString().toLowerCase().endsWith(".txt")){
            throw new ServiceException("Выбран не текстовый файл!");
        }

        try{
            if(Files.size(path) == 0){
                throw new ServiceException("Файл пустой!");
            }
        } catch (IOException e) {
            throw new ServiceException("Не удалось получить файл!");
        }
    }
}
