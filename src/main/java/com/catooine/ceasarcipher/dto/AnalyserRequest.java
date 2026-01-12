package com.catooine.ceasarcipher.dto;


public record AnalyserRequest(
        String filePath,
        AnalyserOperationType operationType,
        String examplePath,
        String outputFileName
) {

    public enum AnalyserOperationType {
        BRUTE("Взлом силой"), ANALYSE("Взлом анализом");

        private final String operationName;

        AnalyserOperationType(String operationName) {
            this.operationName = operationName;
        }

        public String getName() {
            return this.operationName;
        }

        public static AnalyserOperationType getType(String string) {
            if (string == null) {
                throw new NullPointerException();
            }

            if (string.equals(BRUTE.getName())) {
                return BRUTE;
            } else if (string.equals(ANALYSE.getName())) {
                return ANALYSE;
            } else throw new IllegalArgumentException();
        }
    }
}


