package com.catooine.ceasarcipher.cipher;

public class CipherProcess {
    private final Alphabet alphabet;

    public CipherProcess(Alphabet alphabet){
        this.alphabet = alphabet;
    }

    public void crypt(char[] text, int key){
        int len = alphabet.getSize();
        key = (len + key % len) % len;

        for (int index = 0; index < text.length; index++) {
            char character = text[index];
            int oldIndex = alphabet.getIndex(character);

            if(oldIndex == -1) {
                continue;
            }

            boolean upperCase = Character.isUpperCase(character);
            int newIndex = (oldIndex + key) % len;
            char newChar = alphabet.getChar(newIndex);
            text[index] = upperCase ? Character.toUpperCase(newChar) : newChar;
        }
    }
}
