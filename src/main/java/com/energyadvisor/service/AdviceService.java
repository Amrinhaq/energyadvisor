package com.energyadvisor.service;

import com.energyadvisor.ml.EnergyPredictor;
import com.energyadvisor.model.AdviceResult;
import com.energyadvisor.model.UserInput;
import com.energyadvisor.util.SuggestionEngine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdviceService {

    @Autowired
    private EnergyPredictor predictor;

    @Autowired
    private SuggestionEngine suggestionEngine;

    public AdviceResult getAdvice(UserInput input) {
        double predicted = predictor.predict(
            input.getAcHours(),
            input.getTvHours(),
            input.getFridgeHours(),
            input.getUsageTime(),
            input.getMonthlyBill()
        );

        var suggestions = suggestionEngine.generateSuggestions(
            input.getAcHours(),
            input.getTvHours(),
            input.getUsageTime()
        );

        AdviceResult result = new AdviceResult();
        result.setPredictedSavings(predicted);
        result.setSuggestions(suggestions);

        return result;
    }
}
