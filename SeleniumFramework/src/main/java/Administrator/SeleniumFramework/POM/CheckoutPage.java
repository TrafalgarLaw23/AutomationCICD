package Administrator.SeleniumFramework.POM;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Administrator.SeleniumFramework.AbstractComponent.AbstractComponent;

public class CheckoutPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(css="*[placeholder='Select Country']")
	WebElement selectCountry;
	
	
	@FindBy(css="span.ng-star-inserted")
	List<WebElement> countryList;
	
	By submit=By.cssSelector("a[class*='action__submit']");
	
	public void validate(String actualCountry) throws InterruptedException
	{
		selectCountry.sendKeys(actualCountry); 
		explicitWaitisibilityelement(countryList);
		countryList.stream().filter(c->c.getText().equalsIgnoreCase(actualCountry)).findFirst().ifPresent(c->c.click());
		scrollUp();
	}
	
	public ConfirmationPage submitOrder()
	{
		explicitWaitclicableelement(submit);
		driver.findElement(submit).click();
		return new ConfirmationPage(driver);
	}


	
	

}
