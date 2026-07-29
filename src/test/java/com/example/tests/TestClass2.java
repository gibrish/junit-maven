package com.example.tests;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.OS;
import org.junit.jupiter.api.extension.ExtendWith;

import com.example.tests.report.ExtentTestWatcher;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Test Class 2")
@ExtendWith(ExtentTestWatcher.class)
@Disabled
public class TestClass2 { 
	
	@Test
	@DisplayName("TestClass2 test 1")
	public void test1() {
		System.out.println("running test 21");
		assertEquals(2, 2);
	}
	
	@Test
	@DisplayName("TestClass2 test 2")
	public void test2() {
		System.out.println("running test 21");
		assertEquals(2, 2);
	}

}
