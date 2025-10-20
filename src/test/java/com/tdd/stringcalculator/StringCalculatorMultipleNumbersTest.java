package com.tdd.stringcalculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("String Calculator - Multiple Numbers Tests")
public class StringCalculatorMultipleNumbersTest {
    
    private StringCalculator calculator;
    
    @BeforeEach
    public void setUp() {
        calculator = new StringCalculator();
    }
    
    @Test
    public void testThreeNumbers_ShouldReturnSum() {
        assertEquals(6, calculator.add("1,2,3"));
    }
    
    @Test
    public void testFourNumbers_ShouldReturnSum() {
        assertEquals(10, calculator.add("1,2,3,4"));
    }
    
    @Test
    public void testManyNumbers_ShouldReturnSum() {
        assertEquals(15, calculator.add("1,2,3,4,5"));
    }
    
    @Test
    public void testTenNumbers_ShouldReturnSum() {
        assertEquals(55, calculator.add("1,2,3,4,5,6,7,8,9,10"));
    }
}