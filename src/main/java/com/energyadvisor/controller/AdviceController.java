package com.energyadvisor.controller;

import com.energyadvisor.model.AdviceResult;
import com.energyadvisor.model.UserInput;
import com.energyadvisor.service.AdviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class AdviceController {

    @Autowired
    private AdviceService adviceService;

    @PostMapping("/predict-savings")
    public AdviceResult predict(@RequestBody UserInput input) {
        return adviceService.getAdvice(input);
    }
}
