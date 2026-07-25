package com.ibm.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    private final App app = new App();

    @Test
    void testAdd() {
        assertEquals(5, app.add(2, 3));
    }

    @Test
    void testSubtract() {
        assertEquals(1, app.subtract(3, 2));
    }

    @Test
    void testMultiply() {
        assertEquals(6, app.multiply(2, 3));
    }

    @Test
    void testDivide() {
        assertEquals(2.5, app.divide(5, 2), 0.0001);
    }

    @Test
    void testDivideByZeroThrows() {
        assertThrows(ArithmeticException.class, () -> app.divide(5, 0));
    }
}
