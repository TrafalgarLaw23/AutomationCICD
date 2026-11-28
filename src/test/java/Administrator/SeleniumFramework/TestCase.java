package Administrator.SeleniumFramework;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Administrator.SeleniumFramework.TestComponent.RetryAnalyzer;
import Administrator.SeleniumFramework.POM.CartPage;
import Administrator.SeleniumFramework.POM.CatalogPage;
import Administrator.SeleniumFramework.POM.CheckoutPage;
import Administrator.SeleniumFramework.POM.ConfirmationPage;
import Administrator.SeleniumFramework.POM.LandingPage;
import Administrator.SeleniumFramework.POM.OrderPage;
import Administrator.SeleniumFramework.TestComponent.BaseTest;

public class TestCase extends BaseTest 
{

	@Test(dataProvider= "data",groups = {"purchase"}, retryAnalyzer=RetryAnalyzer.class)
	public void placeOrder(HashMap<String,String> input) throws IOException, InterruptedException  {
		
		/*
		 * System.setProperty("webdriver.chrome.driver",
		 * "C:\\work\\chromedriver-win64\\chromedriver.exe");
		 * WebDriverManager.chromedriver().setup(); WebDriver driver = new
		 * ChromeDriver(); driver.manage().window().maximize();
		 */
		
		LandingPage lp=launchApp();
		lp.globalWait();
		/*WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/client");*/
		
		CatalogPage cp =lp.llogin(input.get("userName"),input.get("password"));
		lp.sleep();
		/*
		 * WebElement email=driver.findElement(By.xpath("//label[text()='Email']"));
		 * driver.findElement(with(By.tagName("input")).below(email)).sendKeys(
		 * "TejasMathkar@yopmail.com");
		 * driver.findElement(By.id("userPassword")).sendKeys("Qwerty@123");
		 * driver.findElement(By.id("login")).click(); Thread.sleep(3000);
		 */
		/*
		 * List<WebElement> products
		 * =driver.findElements(By.cssSelector(".card-body b")); WebElement
		 * product=products.stream().filter(p->p.getText().contains("ZARA COAT 3")).
		 * findAny().orElse(null);
		 * 
		 * product.findElement(By.xpath(".//ancestor::div /button[2]")).click();
		 */
		WebElement product=cp.getProductList(input.get("productName"));		
		cp.addToCart(product);
		CartPage cp1=cp.myCart();
		
		
		
		/*
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(
		 * "#toast-container")));
		 * System.out.println(driver.findElement(By.cssSelector("#toast-container")).
		 * getText());
		 * 
		 * wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(
		 * "*[routerlink*='cart']")));
		 * driver.findElement(By.cssSelector("*[routerlink*='cart']")).click();
		 */
		 boolean b=cp1.verify(input.get("productName"));
		 Assert.assertTrue(b);
		
		
		/*
		 * List<WebElement> cartlist=driver.findElements(By.tagName("h3")); boolean
		 * b=cartlist.stream().anyMatch(p->p.getText().contains("ZARA COAT 3"));
		 * Assert.assertTrue(b); Thread.sleep(3000);
		 */
		 CheckoutPage cp2=cp1.checkout();
		  lp.sleep();
			/* driver.findElement(By.xpath("//li/button[text()='Checkout']")).click(); */
		  
			/*
			 * driver.findElement(By.cssSelector("*[placeholder='Select Country']")).
			 * sendKeys("Ind"); List<WebElement> country=driver.findElements(By.cssSelector(
			 * ".ta-results.list-group.ng-star-inserted"));
			 * country.stream().filter(c->c.getText().contains("India")).forEach(c->c.click(
			 * ));
			 */
		  
		  cp2.validate("India");
		  ConfirmationPage cp3=cp2.submitOrder();
			/*
			 * JavascriptExecutor js=(JavascriptExecutor)driver;
			 * js.executeScript("window.scrollBy(0,1000)");
			 */
		  
			/*
			 * By locator=By.cssSelector("a[class*='action__submit']");
			 * //wait.until(ExpectedConditions.elementToBeClickable(locator));
			 * driver.findElement(locator).click();
			 */
		 String text=cp3.capture();
		 Assert.assertEquals(text, "THANKYOU FOR THE ORDER.");
		 browserClose();
		

	}
	@Test(dataProvider= "data",groups = "purchase")
	public void Orderverification(HashMap<String,String> input) throws IOException, InterruptedException
	{
		
		LandingPage lp=launchApp();
		lp.globalWait();
		CatalogPage cp =lp.llogin(input.get("userName"),input.get("password"));
		lp.sleep();
		OrderPage op=cp.OrderPageNavigation();
		op.verifyOrder("ZARA COAT 3");
		Assert.assertTrue(op.verifyOrder(input.get("productName")));
		browserClose();
	}

	
	@DataProvider
	public Object[][] data() throws IOException

	{ /*
		 * HashMap<String,String> map=new HashMap<String,String>(); map.put("userName",
		 * "TejasMathkar@yopmail.com"); map.put("password", "Qwerty@123");
		 * map.put("productName", "ZARA COAT 3");
		 * 
		 * HashMap<String,String> map1=new HashMap<String,String>();
		 * map1.put("userName", "shetty@gmail.com"); map1.put("password",
		 * "Iamking@000"); map1.put("productName", "ZARA COAT 3");
		 */
		List<HashMap<String, String>>map= jsontoHashmap(System.getProperty("user.dir")+"\\src\\test\\java\\Administrator\\SeleniumFramework\\DataUtility\\DataReader.json");
		return new Object[][] {{map.get(0)},{map.get(1)}};
		//return new Object[][] {{"TejasMathkar@yopmail.com","Qwerty@123","ZARA COAT 3"},{"shetty@gmail.com","Iamking@000","ZARA COAT 3"}};
		
	}
}
