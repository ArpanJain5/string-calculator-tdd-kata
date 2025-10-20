package com.tdd.stringcalculator;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
    StringCalculatorBasicTest.class,
    StringCalculatorMultipleNumbersTest.class,
    StringCalculatorNewlineDelimiterTest.class,
    StringCalculatorCustomDelimiterTest.class,
    StringCalculatorNegativeNumbersTest.class
})
public class StringCalculatorTestSuite {
}