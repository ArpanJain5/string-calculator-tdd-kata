package com.tdd.stringcalculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class StringCalculatorNegativeNumbersTest {
    
    private StringCalculator calculator;
    
    @BeforeEach
    public void setUp() {
        calculator = new StringCalculator();
    }
    
    @Test
    public void testSingleNegativeNumber_ShouldThrowException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("-1");
        });
        assertEquals("negative numbers not allowed: -1", exception.getMessage());
    }
    
    @Test
    public void testNegativeNumberInMiddle_ShouldThrowException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("1,-2,3");
        });
        assertEquals("negative numbers not allowed: -2", exception.getMessage());
    }
    
    @Test
    public void testMultipleNegativeNumbers_ShouldShowAllInException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("1,-2,-3,4,-5");
        });
        assertEquals("negative numbers not allowed: -2, -3, -5", exception.getMessage());
    }
    
    @Test
    public void testAllNegativeNumbers_ShouldShowAllInException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("-1,-2,-3");
        });
        assertEquals("negative numbers not allowed: -1, -2, -3", exception.getMessage());
    }
    
    @Test
    public void testNegativeNumberWithCustomDelimiter_ShouldThrowException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("//;\n1;-2;3");
        });
        assertEquals("negative numbers not allowed: -2", exception.getMessage());
    }
    
    @Test
    public void testNegativeNumberWithNewline_ShouldThrowException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.add("1\n-2,3");
        });
        assertEquals("negative numbers not allowed: -2", exception.getMessage());
    }
}