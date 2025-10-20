package com.tdd.stringcalculator;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class StringCalculatorCustomDelimiterTest {
    
    private StringCalculator calculator;
    
    @BeforeEach
    public void setUp() {
        calculator = new StringCalculator();
    }
    
    @Test
    public void testCustomDelimiterSemicolon_ShouldReturnSum() {
        assertEquals(3, calculator.add("//;\n1;2"));
    }
    
    @Test
    public void testCustomDelimiterPipe_ShouldReturnSum() {
        assertEquals(10, calculator.add("//|\n1|2|3|4"));
    }
    
    @Test
    public void testCustomDelimiterDot_ShouldReturnSum() {
        assertEquals(6, calculator.add("//.\n1.2.3"));
    }
    
    @Test
    public void testCustomDelimiterHash_ShouldReturnSum() {
        assertEquals(15, calculator.add("//#\n1#2#3#4#5"));
    }
    
    @Test
    public void testCustomDelimiterStar_ShouldReturnSum() {
        assertEquals(6, calculator.add("//*\n1*2*3"));
    }
    
    @Test
    public void testCustomDelimiterWithNewline_ShouldReturnSum() {
        assertEquals(6, calculator.add("//;\n1;2\n3"));
    }
}