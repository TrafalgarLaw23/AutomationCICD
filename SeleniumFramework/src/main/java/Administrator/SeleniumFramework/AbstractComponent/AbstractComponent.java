package Administrator.SeleniumFramework.AbstractComponent;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Administrator.SeleniumFramework.POM.CartPage;
import Administrator.SeleniumFramework.POM.OrderPage;

public class AbstractComponent 

{
	WebDriver driver;
	WebDriverWait wait;
	
	public AbstractComponent(WebDriver driver)
	
	{
		this.driver=driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(css="*[routerlink*='cart']")
	WebElement cartbutton;
	
	@FindBy(css="button[routerlink*='myorders']")
	WebElement orderButton;
	
	public void globalWait()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	public void explicitWaitVisibilityOfElement(By locator)
	{
		wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public void explicitWaitappearElement(WebElement locator)
	{
		wait.until(ExpectedConditions.visibilityOf(locator));
	}
	
	public void explicitWaitclicableelement(By locator)
	{

	    wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public void explicitWaitclicablewebelement(WebElement locator )
	{

	    wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
	public void explicitWaitisibilityelement(List<WebElement> clist )
	{

		wait.until(ExpectedConditions.visibilityOfAllElements(clist));
	}
	
	public void sleep() throws InterruptedException
	{
		Thread.sleep(3000);
	}
	
	public CartPage myCart()
	{
		explicitWaitclicablewebelement(cartbutton);
		cartbutton.click();
		CartPage cp1=new CartPage(driver);
		return cp1;
	}
	
	public void scrollUp()
	{
		JavascriptExecutor js=(JavascriptExecutor)driver;
		  js.executeScript("window.scrollBy(0,1000)");
	}
	
	public OrderPage OrderPageNavigation()
	{
		orderButton.click();
		
		return new OrderPage(driver);
	}
	
	
}
