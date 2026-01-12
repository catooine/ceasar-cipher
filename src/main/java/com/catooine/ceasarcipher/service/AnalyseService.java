package com.catooine.ceasarcipher.service;

import com.catooine.ceasarcipher.analyser.Analyser;
import com.catooine.ceasarcipher.dto.AnalyserRequest;
import com.catooine.ceasarcipher.validator.ServiceValidator;

public class AnalyseService {
    private ServiceValidator serviceValidator = new ServiceValidator();
    private Analyser analyser = new Analyser();

    public void processAnalyse(AnalyserRequest request){
        serviceValidator.validatePath(request.filePath());
        serviceValidator.validateName(request.outputFileName(), request.filePath());
        switch (request.operationType()){
            case BRUTE -> {
                analyser.bruteForce(request.filePath(), request.outputFileName());
            }
            case ANALYSE -> {
                serviceValidator.validatePath(request.examplePath());
                analyser.statisticalAnalyse(request.filePath(), request.examplePath(), request.outputFileName());
            }
        }
    }
}
