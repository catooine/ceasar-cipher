package com.catooine.ceasarcipher.analyser;

import com.catooine.ceasarcipher.cipher.Alphabet;
import com.catooine.ceasarcipher.cipher.CipherAlphabet;
import com.catooine.ceasarcipher.cipher.CipherProcess;

import java.util.Arrays;

public class BruteForce {
    CipherProcess process;
    Alphabet alphabet;
    AnalyserUtil util;

    public BruteForce() {
        alphabet = new CipherAlphabet();
        process = new CipherProcess(alphabet);
        util = new AnalyserUtil();
    }

    public int simpleBruteForce(String path) {
        char[] originalText = util.getPart(path);
        int cryptKey = 0;

        for (int key = 0; key > -alphabet.getSize(); key--) {
            char[] text = Arrays.copyOf(originalText, originalText.length);

            process.crypt(text, key);

            if (checkSpace(text)) {
                cryptKey = key;
                break;
            }
        }
        return -cryptKey;
    }

    public boolean checkSpace(char[] text) {
        int[] amount = util.amountsByAlphabet(text);
        int symbolIndexInAlphab = 0;
        int symbolValue = 0;

        for (int i = 0; i < alphabet.getSize(); i++) {
            if(amount[i] > symbolValue){
                symbolIndexInAlphab = i;
                symbolValue = amount[i];
            }
        }
        return symbolIndexInAlphab == alphabet.getIndex(' ');
    }
}
