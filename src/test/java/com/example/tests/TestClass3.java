package com.example.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Random;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.TestInstance.Lifecycle;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.example.tests.report.DriverManager;
import com.example.tests.report.ExtentTestWatcher;
import com.example.utils.ConfigReader;

@DisplayName("Test Class 3")
@TestMethodOrder(org.junit.jupiter.api.MethodOrderer.OrderAnnotation.class)
@ExtendWith(ExtentTestWatcher.class)
@TestInstance(Lifecycle.PER_METHOD)
@Execution(ExecutionMode.CONCURRENT)
public class TestClass3 {
	WebDriver driver;

	@BeforeEach

	public void Setup() throws MalformedURLException {
		
		ChromeOptions chromeOptions = new ChromeOptions();
		FirefoxOptions firefoxOptions = new FirefoxOptions();

		Random random = new Random();

		MutableCapabilities options;

		if (random.nextBoolean()) {
		    options = chromeOptions;
		    System.out.println("Running on Chrome");
		} else {
		    options = firefoxOptions;
		    System.out.println("Running on Firefox");
		}
		driver = new RemoteWebDriver(
		        new URL(new ConfigReader().getHubUrl()),
		        options
		);
		  
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().window().maximize(); DriverManager.setDriver(driver);
		 

		DriverManager.setDriver(driver);

	}

	@Test
	@Order(1)
	@DisplayName("TestClass3 test 1")
	public void test1() throws InterruptedException {
		Thread.sleep(1000);
		driver.navigate().to(new ConfigReader().getAppbUrl());
	}

	@Test
	@Order(2)
	@DisplayName("TestClass3 test 2")
	public void test2() throws InterruptedException {
		Thread.sleep(1000);
		driver.navigate().to(new ConfigReader().getAppbUrl());
	}
	
	@Test
	@Order(2)
	@DisplayName("TestClass3 test 2")
	public void test23() throws InterruptedException {
		Thread.sleep(1000);
		driver.navigate().to(new ConfigReader().getAppbUrl());
	}
	
	@Test
	@Order(2)
	 @RepeatedTest(10)
	@DisplayName("TestClass3 test 2")
	public void test2e3() throws InterruptedException {
		Thread.sleep(1000);
		driver.navigate().to(new ConfigReader().getAppbUrl());
	}

	@AfterEach
	public void tearDown() throws InterruptedException {

		System.out.println("TestClass3 tearDown called");
		/*
		 * if (driver != null) { Thread.sleep(5000); driver.quit(); }
		 */

		System.out.println("TestClass3 driver quit");

	}

}
