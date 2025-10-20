package com.tdd.stringcalculator;

public class StringCalculator {
    
    public int add(String numbers) {
        if (numbers.isEmpty()) {
            return 0;
        }
        
        DelimiterParser delimiterParser = new DelimiterParser();
        ParsedInput parsedInput = delimiterParser.parse(numbers);
        
        NumberProcessor numberProcessor = new NumberProcessor();
        return numberProcessor.processAndSum(parsedInput.getNumbers(), parsedInput.getDelimiter());
    }
}