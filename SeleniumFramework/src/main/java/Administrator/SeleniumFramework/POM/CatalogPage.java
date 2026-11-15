package Administrator.SeleniumFramework.POM;



import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Administrator.SeleniumFramework.AbstractComponent.AbstractComponent;

public class CatalogPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CatalogPage(WebDriver driver)
	
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(css= ".card-body b")
	List<WebElement> products;
	
	
	
	By container=By.cssSelector("#toast-container");
	
	By cart =By.cssSelector("*[routerlink*='cart']");
	
	By addcartbutton= By.xpath(".//ancestor::div /button[2]");
	
	public WebElement getProductList(String pName )
	{
		WebElement product=products.stream().filter(p->p.getText().contains(pName)).findAny().orElse(null);
		
		return product;
	}
	
	public void addToCart(WebElement product )
	{
		product.findElement(addcartbutton).click();
		explicitWaitVisibilityOfElement(container);
		
	}
	

	


	
	

}
