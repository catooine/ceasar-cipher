package com.catooine.ceasarcipher.analyser;

import com.catooine.ceasarcipher.cipher.Alphabet;
import com.catooine.ceasarcipher.cipher.CipherAlphabet;
import com.catooine.ceasarcipher.file.FileManager;

import java.util.HashMap;
import java.util.Map;

public class AnalyserUtil {
    FileManager manager;
    Alphabet alphabet;

    public AnalyserUtil(){
        manager = new FileManager();
        alphabet = new CipherAlphabet();
    }

    public char[] getPart(String path) { // Получаем часть текста на анализ
        StringBuilder builder = new StringBuilder();
        int count = 0;

        try {
            char[] text;
            while ((text = manager.readFile(path)).length > 0 && count++ < 5) {
                builder.append(text);
            }
        } finally {
            manager.endReading();
        }
        return builder.toString().toCharArray();
    }

    public int[] amountsByAlphabet(char[] text) { // Получаем кол-во символов из алфавита в тексте
        Map<Character, Integer> stats = new HashMap<>();
        int[] amountsByAlphabet = new int[alphabet.getSize()];

        for (char character : text) {
            character = Character.toLowerCase(character);
            if (stats.containsKey(character)) {
                stats.compute(character, (k, v) -> v + 1);
            } else {
                stats.put(character, 1);
            }
        }

        for (int i = 0; i < alphabet.getSize(); i++) {
            char fromAlphabet = alphabet.getChar(i);
            amountsByAlphabet[i] = stats.getOrDefault(fromAlphabet, 0);
        }
        return amountsByAlphabet;
    }

    public double[] frequenciesByAlphabet(char[] text) { // Получаем частоту символов из алфавита в тексте
        int[] amountsByAlphabet = amountsByAlphabet(text);
        double[] frequenciesByAlphabet = new double[alphabet.getSize()];
        int all = 0;

        for (int number : amountsByAlphabet) {
            all += number;
        }

        for (int i = 0; i < alphabet.getSize(); i++) {
            frequenciesByAlphabet[i] = Math.round((double)(amountsByAlphabet[i] * 10000) / all) / 100.0;
        }

        return frequenciesByAlphabet;
    }
}
