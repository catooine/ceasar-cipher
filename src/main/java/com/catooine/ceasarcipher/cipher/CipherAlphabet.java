package com.catooine.ceasarcipher.cipher;

import java.util.HashMap;
import java.util.Map;

public class CipherAlphabet implements Alphabet {
    private static final String ALPHABET = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String SYMBOLS = "1234567890-=!\"@№#;$%:^?&*()_`~[{]}\\/|',.<> ";

    private final char[] alphabetByIndex;
    private final Map<Character, Integer> alphabetByChar;

    public CipherAlphabet(){
        alphabetByIndex = (ALPHABET+SYMBOLS).toCharArray();
        alphabetByChar = new HashMap<>();
        for (int index = 0; index < getSize(); index++) {
            alphabetByChar.put(alphabetByIndex[index], index);
        }
    }

    @Override
    public int getSize(){
        return alphabetByIndex.length;
    }

    @Override
    public int getIndex(char character){
        return alphabetByChar.getOrDefault(Character.toLowerCase(character), -1);
    }

    @Override
    public char getChar(int index){
        return alphabetByIndex[index];
    }
}