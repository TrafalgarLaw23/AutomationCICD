package Administrator.SeleniumFramework.POM;



import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Administrator.SeleniumFramework.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(tagName= "h3")
	List<WebElement> cartlist;
	
	@FindBy(xpath="//li/button[text()='Checkout']")
	WebElement checkoutbutton;
	
	
	
	public boolean verify(String pName)
	
	{
		  boolean match=cartlist.stream().anyMatch(p->p.getText().contains(pName));
		  return match;
		 
	}

	
	public CheckoutPage checkout()
	{
		 checkoutbutton.click();
		 CheckoutPage cp2=new CheckoutPage(driver);
		 return cp2;
	}
	


	
	

}
