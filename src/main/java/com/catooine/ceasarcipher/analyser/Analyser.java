package com.catooine.ceasarcipher.analyser;

import com.catooine.ceasarcipher.cipher.CaesarCipher;
import com.catooine.ceasarcipher.file.FileValidator;

public class Analyser {
    private BruteForce force;
    private StatisticalAnalyser statistical;
    private FileValidator validator;
    private CaesarCipher cipher;

    public Analyser(){
        force = new BruteForce();
        statistical = new StatisticalAnalyser();
        validator = new FileValidator();
        cipher = new CaesarCipher();
    }

    public void bruteForce(String originalPath, String name){
        validator.validateForReading(originalPath);
        validator.validateName(name);
        validator.validateForWriting(name, originalPath);
        int key = force.simpleBruteForce(originalPath);
        if(key > 0) {
            cipher.decrypt(originalPath, name, Integer.toString(key));
        } else throw new RuntimeException("Не нуждается в дешифровке.");
    }

    public void statisticalAnalyse(String originalPath, String examplePath, String name){
        validator.validateForReading(originalPath);
        validator.validateForReading(examplePath);
        validator.validateName(name);
        validator.validateForWriting(name, originalPath);
        int key = statistical.analyse(originalPath, examplePath);
        if(key > 0) {
            cipher.decrypt(originalPath, name, Integer.toString(key));
        } else throw new RuntimeException("Не нуждается в дешифровке.");
    }
}
