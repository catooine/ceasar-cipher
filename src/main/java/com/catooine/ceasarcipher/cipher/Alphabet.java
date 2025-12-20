package com.catooine.ceasarcipher.cipher;

public interface Alphabet {
    int getSize();

    int getIndex(char character);

    char getChar(int index);
}
