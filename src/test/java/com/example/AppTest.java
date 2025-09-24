package com.example;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import io.qameta.allure.Description;

public class AppTest {

    @Test
    @Description("Simple test to check addition")
    public void testAddition() {
        int a = 5;
        int b = 10;
        int sum = a + b;
        assertEquals(sum, 15, "Sum should be 15");
    }
    @Test
    @Description("Simple test to check substraction")
    public void testSub() {
        int a = 20;
        int b = 10;
        int sub = a - b;
        assertEquals(sub, 10, "Sub should be 10");
    }
     @Test
    @Description("Simple test to check multiplication")
    public void testMul() {
        int a = 20;
        int b = 10;
        int mul = a * b;
        assertEquals(mul, 200, "Mul should be 200");
    }
}
