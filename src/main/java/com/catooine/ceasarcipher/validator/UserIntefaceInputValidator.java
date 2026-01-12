package com.catooine.ceasarcipher.validator;

import com.catooine.ceasarcipher.exception.UserInterfaceException;

public class UserIntefaceInputValidator {

    public void validateKey(String key) {
        if(key == null || key.isBlank()){
            throw new UserInterfaceException("Введите ключ!");
        }

        if (!key.matches("\\d+")) {
            throw new UserInterfaceException("В ключ только цифры!");
        }
    }

    public void validateBlank(String value, String defaultValue, String message) {
        if (value == null || value.equals(defaultValue)) {
            throw new UserInterfaceException(message);
        }
    }

    public void validateBlankName(String value) {
        if (value == null || value.isBlank()) {
            throw new UserInterfaceException("Пустое имя!");
        }
    }

    public boolean validateBlankCombobox(String value, String defaultValue) {
        if (value == null || value.equals(defaultValue)) {
            throw new UserInterfaceException("Не выбран тип!");
        } else {
            return true;
        }
    }

    public void validateBlankFile(String value) {
        if (value == null) {
            throw new UserInterfaceException("Не выбран файл!");
        }
    }
}
