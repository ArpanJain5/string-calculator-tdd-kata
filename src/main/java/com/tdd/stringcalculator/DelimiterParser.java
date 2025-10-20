package com.tdd.stringcalculator;

import java.util.regex.Pattern;

public class DelimiterParser {
    
    private static final String DEFAULT_DELIMITER = ",|\n";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    
    public ParsedInput parse(String input) {
        String delimiter = DEFAULT_DELIMITER;
        String numbersToProcess = input;
        
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            int delimiterEndIndex = input.indexOf("\n");
            String customDelimiter = input.substring(2, delimiterEndIndex);
            delimiter = Pattern.quote(customDelimiter) + "|\n";
            numbersToProcess = input.substring(delimiterEndIndex + 1);
        }
        
        return new ParsedInput(delimiter, numbersToProcess);
    }
}