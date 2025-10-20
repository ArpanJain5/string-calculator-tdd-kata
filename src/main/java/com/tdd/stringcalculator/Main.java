package com.tdd.stringcalculator;

public class Main {
    
    public static void main(String[] args) {
        StringCalculator calculator = new StringCalculator();
        
        System.out.println("=== String Calculator Demo ===\n");
        
        demonstrateCalculation(calculator, "", "Empty string");
        demonstrateCalculation(calculator, "1", "Single number");
        demonstrateCalculation(calculator, "1,5", "Two numbers");
        demonstrateCalculation(calculator, "1,2,3,4,5", "Multiple numbers");
        demonstrateCalculation(calculator, "1\n2,3", "Newline delimiter");
        demonstrateCalculation(calculator, "//;\n1;2;3", "Custom delimiter");
        
        System.out.println("\n=== Exception Examples ===\n");
        
        try {
            calculator.add("1,-2,3");
        } catch (IllegalArgumentException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        
        System.out.println("\n=== Demo Complete ===");
    }
    
    private static void demonstrateCalculation(StringCalculator calculator, 
                                               String input, String description) {
        System.out.println("Test: " + description);
        System.out.println("Input: \"" + input.replace("\n", "\\n") + "\"");
        int result = calculator.add(input);
        System.out.println("Output: " + result);
        System.out.println();
    }
}