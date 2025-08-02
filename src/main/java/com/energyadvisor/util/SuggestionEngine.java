package com.energyadvisor.util;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class SuggestionEngine {

    public List<String> generateSuggestions(double acHours, double tvHours, int usageTime) {
        List<String> tips = new ArrayList<>();

        if (usageTime == 1) {
            tips.add("Shift major appliance usage to off-peak hours for extra savings.");
        }
        if (acHours > 8) {
            tips.add("Reduce AC usage to 6-8 hours to save more.");
        }
        if (tvHours > 5) {
            tips.add("Limit TV time to 3-4 hours daily.");
        }
        tips.add("Consider using energy-efficient appliances.");

        return tips;
    }
}
