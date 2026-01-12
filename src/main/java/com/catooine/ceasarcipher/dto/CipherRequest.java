package com.catooine.ceasarcipher.dto;


public record CipherRequest(
        String filePath,
        CipherOperationType operationType,
        String key,
        String outputFileName
) {

    public enum CipherOperationType {
        ENCRYPT("Шифровка"), DECRYPT("Расшифровка");

        private final String operationName;

        CipherOperationType(String operationName) {
            this.operationName = operationName;
        }

        public String getName() {
            return this.operationName;
        }

        public static CipherOperationType getType(String string) {
            if (string == null) {
                throw new NullPointerException();
            }

            if (string.equals(ENCRYPT.getName())) {
                return ENCRYPT;
            } else if (string.equals(DECRYPT.getName())) {
                return DECRYPT;
            } else throw new IllegalArgumentException();
        }
    }
}
