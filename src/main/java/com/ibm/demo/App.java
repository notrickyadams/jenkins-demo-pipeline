package com.ibm.demo;

/**
 * A tiny calculator app used to demonstrate a real Jenkins CI/CD pipeline:
 * build, unit test, static analysis, package, and archive.
 */
public class App {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println("2 + 3 = " + app.add(2, 3));
        System.out.println("Jenkins demo app running successfully.");
    }
}
