package com.catooine.ceasarcipher.analyser;

import com.catooine.ceasarcipher.cipher.Alphabet;
import com.catooine.ceasarcipher.cipher.CipherAlphabet;
import com.catooine.ceasarcipher.cipher.CipherProcess;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class StatisticalAnalyser {
    Alphabet alphabet;
    CipherProcess process;
    AnalyserUtil util;

    public StatisticalAnalyser() {
        alphabet = new CipherAlphabet();
        process = new CipherProcess(alphabet);
        util = new AnalyserUtil();
    }

    public int analyse(String encryptedPath, String examplePath) {
        Map<Integer, double[]> keysFrequencies = getKeysFrequencies(encryptedPath);
        double[] exampleFrequencies = util.frequenciesByAlphabet(util.getPart(examplePath));

        return getDecryptKey(exampleFrequencies, keysFrequencies);
    }


    private Map<Integer, double[]> getKeysFrequencies(String encryptedPath){
        char[] ogPart = util.getPart(encryptedPath);
        Map<Integer, double[]> keys = new HashMap<>();

        for (int key = 0; key > -alphabet.getSize(); key--) {
            char[] copy = Arrays.copyOf(ogPart, ogPart.length);
            process.crypt(copy, key);
            double[] copyFreq = util.frequenciesByAlphabet(copy);
            keys.put(key, copyFreq);
        }

        return keys;
    }

    private int getDecryptKey(double[] exampleFrequencies, Map<Integer, double[]> keysFrequencies){
        int cryptKey = 0;
        double max = 0.0;

        for (int key : keysFrequencies.keySet()) {
            double[] keyFrequencies = keysFrequencies.get(key);
            double value = 0.0;

            for (int i = 0; i < alphabet.getSize(); i++) {
                value += keyFrequencies[i] * exampleFrequencies[i];
            }

            if (value > max) {
                cryptKey = key;
                max = value;
            }
        }

        return -cryptKey;
    }
}
