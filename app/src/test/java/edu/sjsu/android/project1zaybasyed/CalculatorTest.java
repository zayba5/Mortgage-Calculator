package edu.sjsu.android.project1zaybasyed;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
public class CalculatorTest {
    private final double principle = 10000.0;

    @Test
    public void testNoTax() {
        double actual = Calculator.calculate(principle, 5.5, 15, false);
        double expected = 81.71;
        assertEquals(expected, actual, 0.001);
    }

    @Test
    public void testWithTax() {
        double actual = Calculator.calculate(principle, 5.5, 15, true);
        double expected = 91.71; // Example value with tax
        assertEquals(expected, actual, 0.001);
    }

    @Test
    public void testZeroRate() {
        double actual = Calculator.calculate(principle, 0.0, 15, false);
        double expected = 55.56; // Principle divided by total months
        assertEquals(expected, actual, 0.001);
    }
}

