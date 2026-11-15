package Administrator.SeleniumFramework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Report {
	ExtentReports extent;
    ExtentTest test;
    WebDriver driver;
    
	@BeforeTest
	public void extentreports() {
		String path = System.getProperty("user.dir")
				+ "//src//test//java//Administrator//SeleniumFramework//Reports//index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation");
		reporter.config().setDocumentTitle("Test Result");

		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Tejas Mathkar");
	}

@Test
	public void init() {
	
		ExtentTest test =extent.createTest("init");
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("TejasMathkar@yopmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Qwerty@123");
		driver.findElement(By.id("login")).click();
		test.addScreenCaptureFromBase64String("base64");
		extent.flush();
	}

}
