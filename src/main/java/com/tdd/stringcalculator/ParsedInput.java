package com.tdd.stringcalculator;

public class ParsedInput {
    
    private final String delimiter;
    private final String numbers;
    
    public ParsedInput(String delimiter, String numbers) {
        this.delimiter = delimiter;
        this.numbers = numbers;
    }
    
    public String getDelimiter() {
        return delimiter;
    }
    
    public String getNumbers() {
        return numbers;
    }
}