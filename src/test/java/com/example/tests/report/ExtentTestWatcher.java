package com.example.tests.report;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.model.Media;
import org.openqa.selenium.io.FileHandler;

public class ExtentTestWatcher implements TestWatcher, AfterAllCallback {

	@Override
	public void testSuccessful(ExtensionContext context) {
		System.out.println("Test Successful: " + context.getDisplayName());
		ExtentTest test = ExtentManager.getExtent().createTest(context.getDisplayName());
		test.log(Status.PASS, "This is a logging event for MyFirstTest, and it passed!");

		test.info("dsdsds");
		// test.warning("warnning timeout");
		WebDriver driver = DriverManager.getDriver();

		// Check if driver is not null before attempting screenshot
		if (driver != null) {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			File destination = new File("D://homepage.png");
			try {
				FileHandler.copy(source, destination);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			// test.info("Test Passed",
			// MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotBase64).build());
			test.info("Test Passed", MediaEntityBuilder.createScreenCaptureFromPath("D://homepage.png").build());
			driver.quit();
		}

		test.pass("Test Passed");
		test.assignAuthor("Ajay Bhalekar");

	}

	@Override
	public void testFailed(ExtensionContext context, Throwable cause) {
		ExtentTest test = ExtentManager.getExtent().createTest(context.getDisplayName());

		test.fail(cause);
		WebDriver driver = DriverManager.getDriver();

		// Check if driver is not null before attempting screenshot
		if (driver != null) {
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			File destination = new File("D://homepage.png");
			try {
				FileHandler.copy(source, destination);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			test.fail("Test failed", MediaEntityBuilder.createScreenCaptureFromPath("D://homepage.png").build());
			driver.quit();
		}
	}

	@Override
	public void afterAll(ExtensionContext context) {

		ExtentManager.getExtent().flush();
	}

	public void testDisabled(ExtensionContext context, Optional<String> reason) {
		// ExtentTest test = ExtentManager.getExtent()
		// .createTest(context.getDisplayName());
		//
		// test.skip("test disabled");
	}

}
