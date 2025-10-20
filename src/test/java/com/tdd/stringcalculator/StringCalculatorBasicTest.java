package com.tdd.stringcalculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("String Calculator - Basic Tests")
public class StringCalculatorBasicTest {
    
    private StringCalculator calculator;
    
    @BeforeEach
    public void setUp() {
        calculator = new StringCalculator();
    }
    
    @Test
    @DisplayName("Empty string should return 0")
    public void testEmptyString_ShouldReturnZero() {
        assertEquals(0, calculator.add(""));
    }
    
    @Test
    @DisplayName("Single number should return that number")
    public void testSingleNumber_ShouldReturnTheNumber() {
        assertEquals(1, calculator.add("1"));
    }
    
    @Test
    @DisplayName("Two numbers should return sum")
    public void testTwoNumbers_ShouldReturnSum() {
        assertEquals(6, calculator.add("1,5"));
    }
    
    @Test
    @DisplayName("Two numbers with zero should work")
    public void testTwoNumbersWithZero_ShouldReturnCorrectSum() {
        assertEquals(5, calculator.add("0,5"));
    }
}