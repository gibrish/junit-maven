package com.example.tests;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.extension.ExtendWith;

import com.example.tests.report.ExtentTestWatcher;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;

@DisplayName("Test Class 4")
@ExtendWith(ExtentTestWatcher.class)
@Disabled
//adding comment
//another comment
public class TestClass4 {

	@Test
	@DisplayName("TestClass4 test 1")
	public void test1() {
		System.out.println("running TestClass4 test 1");
		assertEquals(2, 2);
	}

	@Test
	@DisplayName("TestClass4 test 2")
	public void test2() {
		System.out.println("running TestClass4 test 2");
		assertEquals(2, 2);
	}

}
