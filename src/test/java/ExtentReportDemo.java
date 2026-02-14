import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ExtentReportDemo {

    ExtentReports extent;

    @BeforeTest
    public void config()
    {
        ExtentSparkReporter reporter = new ExtentSparkReporter(System.getProperty("user.dir")+"/reports/index.html");

        reporter.config().setReportName("Web Automation Results");

        reporter.config().setDocumentTitle("Test Results");

        extent = new ExtentReports();

        extent.attachReporter(reporter);

        extent.setSystemInfo("Tester", "Selenium TestNG");

    }

    @Test
    public void initialDeom() throws IOException, InterruptedException {

        ExtentTest test = extent.createTest("Initial Demo");

        Properties prop = new Properties();
        FileInputStream fileInputStream = new FileInputStream(System.getProperty("user.dir")+"/resources/GlobalData.properties");
        prop.load(fileInputStream);

        String browserName = prop.getProperty("browser");
        String AppUrl = prop.getProperty("AppUrl");

        WebDriver driver = new ChromeDriver();

        Thread.sleep(3000);

        driver.get(AppUrl);

        System.out.println("Title = "+driver.getTitle());

        driver.close();

        test.fail("Result do not match"); //explicitly failing.

        extent.flush();

        System.out.println(browserName);

        System.out.println(AppUrl);


    }



}
