package com.tdd.stringcalculator;

import java.util.ArrayList;
import java.util.List;

public class NumberProcessor {
    
    public int processAndSum(String numbersString, String delimiter) {
        String[] tokens = numbersString.split(delimiter);
        
        int sum = 0;
        List<Integer> negatives = new ArrayList<>();
        
        for (String token : tokens) {
            if (!token.isEmpty()) {
                int num = Integer.parseInt(token.trim());
                
                if (num < 0) {
                    negatives.add(num);
                }
                
                sum += num;
            }
        }
        
        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException(
                "negative numbers not allowed: " + formatNegatives(negatives)
            );
        }
        
        return sum;
    }
    
    private String formatNegatives(List<Integer> negatives) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < negatives.size(); i++) {
            sb.append(negatives.get(i));
            if (i < negatives.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}