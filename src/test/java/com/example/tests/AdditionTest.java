package com.example.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;

import com.example.tests.report.ExtentTestWatcher;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Order;

@TestMethodOrder(org.junit.jupiter.api.MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_METHOD)
@ExtendWith(ExtentTestWatcher.class)
@Disabled
class AdditionTest {
	
	/*
	 * AdditionTest() { System.out.println("AdditionTest Constructor called"); }
	 */

    private int sum = 1;

    @Order(1)
    @Test
    void addingTwoReturnsThree() {
    	System.out.println("1 Test addingTwoReturnsThree called");
        sum += 2;
        assertEquals(3, sum);
    }

    @Order(2)
    @Test
    void addingThreeReturnsFour() {
    	System.out.println("2 Test addingThreeReturnsFour called");
        sum += 3;
        assertEquals(4, sum);
    }
    
    @BeforeAll
    static void beforeAll() {
    	
		System.out.println("Before all tests");
	}
    
    @AfterAll
	static void afterAll() {
    	System.out.println("After all tests");
    }
}
