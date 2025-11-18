package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    
    private static ExtentReports extent;
    
    public static ExtentReports createInstance() {
        String fileName = System.getProperty("user.dir") + "/test-output/ExtentReport.html";
        
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter(fileName);
        
        htmlReporter.config().setTheme(Theme.STANDARD);
        htmlReporter.config().setDocumentTitle("Báo Cáo Kiểm Thử Tự Động");
        htmlReporter.config().setEncoding("utf-8");
        htmlReporter.config().setReportName("Kết Quả Kiểm Thử DemoBlaze");
        
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        extent.setSystemInfo("Tester", "Sinh Vien");
        extent.setSystemInfo("Project", "DemoBlaze Automation");
        
        return extent;
    }
}