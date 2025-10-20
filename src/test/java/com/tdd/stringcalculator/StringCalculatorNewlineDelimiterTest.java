package com.tdd.stringcalculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class StringCalculatorNewlineDelimiterTest {
    
    private StringCalculator calculator;
    
    @BeforeEach
    public void setUp() {
        calculator = new StringCalculator();
    }
    
    @Test
    public void testNewlineDelimiter_ShouldReturnSum() {
        assertEquals(6, calculator.add("1\n2,3"));
    }
    
    @Test
    public void testMultipleNewlines_ShouldReturnSum() {
        assertEquals(10, calculator.add("1\n2\n3,4"));
    }
    
    @Test
    public void testOnlyNewlines_ShouldReturnSum() {
        assertEquals(6, calculator.add("1\n2\n3"));
    }
    
    @Test
    public void testMixedDelimiters_ShouldReturnSum() {
        assertEquals(10, calculator.add("1\n2,3\n4"));
    }
}