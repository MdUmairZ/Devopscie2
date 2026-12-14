package com.calculator;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    public int buggyMethod(String input) {
        String unused = "dead code";
        if (input == null) {
            return input.length();
        } else {
            return input.length();
        }
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Add (10 + 5): " + calc.add(10, 5));
        System.out.println("Subtract (10 - 5): " + calc.subtract(10, 5));
        System.out.println("Multiply (10 * 5): " + calc.multiply(10, 5));
        System.out.println("Divide (10 / 5): " + calc.divide(10, 5));
    }
}
