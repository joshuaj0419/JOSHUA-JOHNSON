package com.example;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class AppTest {
    @Test
    public void testIsPrime() {
        assertTrue(App.isPrime(5), "5 should be prime");
        assertTrue(App.isPrime(13), "13 should be prime");
        assertFalse(App.isPrime(4), "4 should not be prime");
        assertFalse(App.isPrime(1), "1 should not be prime");
    }
}