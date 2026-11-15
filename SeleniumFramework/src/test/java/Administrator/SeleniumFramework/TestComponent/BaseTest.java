package Administrator.SeleniumFramework.TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Administrator.SeleniumFramework.POM.LandingPage;

public class BaseTest {

	WebDriver driver;
	String url;
	
	public WebDriver initialiseDriver() throws IOException
	{
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\Administrator\\SeleniumFramework\\resources\\GlobalData.properties");
		prop.load(fis);
		 url=prop.getProperty("url");
		 String browserName= System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
		//String browserName=prop.getProperty("browser");
		if(browserName.contains("chrome"))
		{
			ChromeOptions options=new ChromeOptions();
			if(browserName.contains("headless"))
			{
			options.addArguments("headless");
			}
			System.setProperty("webdriver.chrome.driver", "C:\\work\\chromedriver-win64\\chromedriver.exe");
			//WebDriverManager.chromedriver().setup();
			 driver = new ChromeDriver(options);
			driver.manage().window().maximize();
		}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			System.setProperty("webdriver.gecko.driver", "C:\\work\\geckodriver-v0.37.1-win64\\geckodriver.exe");
			//WebDriverManager.chromedriver().setup();
			 driver = new FirefoxDriver();
			driver.manage().window().maximize();
		}
		driver.manage().window().maximize();
		return driver;
	}
	
	
	public List<HashMap<String,String>> jsontoHashmap(String filePath) throws IOException
	{
		File f=new File(filePath);
		String content= FileUtils.readFileToString(f,StandardCharsets.UTF_8);
		
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(content,new TypeReference<List<HashMap<String,String>>>(){});
		return data;
	}
	
	
	public LandingPage launchApp() throws IOException
	{
		initialiseDriver();
		LandingPage lp=new LandingPage(driver);
		lp.navigateUrl(url);
		return lp;		
	}
	
	public void browserClose()
	{
		if (driver != null) {
			driver.quit();
			driver = null;
		}

	}
	
	public String takeScreenshot(String testCaseName,WebDriver driver) throws IOException
	{
		File fs=new File(System.getProperty("user.dir")+"//reports//"+testCaseName+".png");
		File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE); 
		FileUtils.copyFile(screenshotFile, fs);
		return System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
}
	

	
}
