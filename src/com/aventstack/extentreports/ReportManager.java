package com.aventstack.extentreports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ReportManager {
    public static ExtentReports extent;
    public static ExtentTest test;

    public static void setupReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("GoIbiboReport.html");
        spark.config().setDocumentTitle("GoIbibo Automation Report");
        spark.config().setReportName("Flight Booking Test");

        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Tester", "Rasika");
        extent.setSystemInfo("Browser", "Chrome");
    }

    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
