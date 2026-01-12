package com.catooine.ceasarcipher.service;

import com.catooine.ceasarcipher.cipher.CaesarCipher;
import com.catooine.ceasarcipher.dto.CipherRequest;
import com.catooine.ceasarcipher.validator.ServiceValidator;

public class CipherService {
    private ServiceValidator serviceValidator = new ServiceValidator();
    private CaesarCipher cipher = new CaesarCipher();

    public void processCipher(CipherRequest request){
        serviceValidator.validatePath(request.filePath());
        serviceValidator.validateName(request.outputFileName(), request.filePath());
        switch(request.operationType()){
            case ENCRYPT -> {
                cipher.encrypt(request.filePath(), request.outputFileName(), request.key());
            }
            case DECRYPT -> {
                cipher.decrypt(request.filePath(), request.outputFileName(), request.key());
            }
        }
    }
}
