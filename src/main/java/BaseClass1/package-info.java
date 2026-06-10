 package BaseClass1

import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class BaseClass1 {

    public WebDriver driver;
    public static ExtentSparkReporter reporter;
    public static ExtentReports extent;
    public static ExtentTest test;

    // ✅ Run once
    @BeforeTest
    public void setupReport() {
        reporter = new ExtentSparkReporter("Reports/myreport.html"); // FIXED PATH
        reporter.config().setDocumentTitle("Automation Report");
        reporter.config().setReportName("Functional Test");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);

        extent.setSystemInfo("HostName", "localhost");
        extent.setSystemInfo("OS", "Windows 10");
        extent.setSystemInfo("Tester", "ABC");
    }

    // ✅ Run before each test
    @BeforeMethod
    public void setup(Method method) {
        test = extent.createTest(method.getName()); // IMPORTANT

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");
         

     }

    // ✅ Handle result + close browser
    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.SUCCESS) {
            test.log(Status.PASS, "Test Passed: " + result.getName());
        } 
        else if (result.getStatus() == ITestResult.FAILURE) {
            test.log(Status.FAIL, "Test Failed: " + result.getName());
            test.log(Status.FAIL, result.getThrowable());
        } 
        else if (result.getStatus() == ITestResult.SKIP) {
            test.log(Status.SKIP, "Test Skipped: " + result.getName());
        }

        driver.quit();
    }

    // ✅ Flush once
    @AfterSuite
    public void endReport() {
        extent.flush();
    }
}
