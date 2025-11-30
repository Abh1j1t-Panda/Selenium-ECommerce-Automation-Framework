package com.automation.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    
    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            // 1. Point to where the report will be saved
            String reportPath = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
            
            // 2. Create the Spark Reporter (HTML configuration)
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            spark.config().setTheme(Theme.DARK);
            spark.config().setDocumentTitle("Automation Resume Project");
            spark.config().setReportName("E-Commerce Test Results");

            // 3. Attach reporter to Extent
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "Your Name");
            extent.setSystemInfo("Browser", "Chrome");
        }
        return extent;
    }
}