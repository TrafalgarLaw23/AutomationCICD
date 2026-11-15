package Administrator.SeleniumFramework.POM;



import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Administrator.SeleniumFramework.AbstractComponent.AbstractComponent;

public class OrderPage extends AbstractComponent{
	
	WebDriver driver;
	
	public OrderPage(WebDriver driver)
	
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
@FindBy(css="tr.ng-star-inserted td:nth-child(3)")
List<WebElement> ProdList;

public boolean verifyOrder(String pName )
{
	boolean order=ProdList.stream().anyMatch(c->c.getText().equalsIgnoreCase(pName));
	
	return order;
}

	
	

}
