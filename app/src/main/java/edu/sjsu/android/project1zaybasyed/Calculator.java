package edu.sjsu.android.project1zaybasyed;

public class Calculator {
    public static double calculate(double principle, double rate, int years, boolean hasTax) {
        double result;
        double J = rate / 12.0 / 100;
        int N = years * 12;
        double tax = hasTax ? 0.1 / 100 * principle : 0.0;

        if (rate == 0.0) {
            result = principle / N + tax;
        } else {
            double temp = 1 - Math.pow(1 + J, -N);
            result = (principle * J) / temp + tax;
        }

        // Round to 2 decimal places
        return Math.round(result * 100.0) / 100.0;
    }
}
