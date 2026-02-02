package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter reporter =
                    new ExtentSparkReporter("target/extent-report/AutomationReport.html");

            reporter.config().setReportName("DemoQA Automation Report");
            reporter.config().setDocumentTitle("TestNG Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Project", "DemoQA Practice Form");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Tester", "Madhu");
        }
        return extent;
    }
}
