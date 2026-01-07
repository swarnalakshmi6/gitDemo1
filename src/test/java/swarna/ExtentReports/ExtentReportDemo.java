package swarna.ExtentReports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ExtentReportDemo {

    ExtentReports extentReports;
    @BeforeTest
    public void config(){
        String reportPath = System.getProperty("user.dir")+"\\reports\\index.html";
        ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(reportPath);
        //report name
        extentSparkReporter.config().setReportName("Web Automation Result");
        //document title
        extentSparkReporter.config().setDocumentTitle("Test Results");

        extentReports = new ExtentReports();
        extentReports.attachReporter(extentSparkReporter);
        //setting tester name
        extentReports.setSystemInfo("Tester","Swarna");
    }
    @Test
    public void initialDemo(){

        //calling the extent report class
        ExtentTest test = extentReports.createTest("Test Results Demo");
        System.setProperty("webdriver.chrome.driver","C:\\Users\\Swarna lakshmi\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe\\");
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/client/#/auth/login");
        System.out.println(driver.getTitle());
        test.addScreenCaptureFromBase64String("screenshot");
        //failing the test case
        test.fail("Results do not match");
        //after completed of report
        //flush (Close) the extent report
        //in last tc wwe have to mention
        extentReports.flush();
    }
}
