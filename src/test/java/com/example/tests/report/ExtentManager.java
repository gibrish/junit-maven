package com.example.tests.report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	private static final ExtentReports extent = createInstance();
	private static ExtentReports createInstance() {
 
		String reportPath1 = "target/test-output/ExtentReport.html";
		String reportPath2 = "/dev/shm/ExtentReport.html";
        ExtentSparkReporter spark =
                new ExtentSparkReporter(reportPath1);

        spark.config().setDocumentTitle("Automation Report");
        spark.config().setReportName("Functional Test");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);

        return extent;
    }
	
	public static ExtentReports getExtent() {
        return extent;
    }
}
