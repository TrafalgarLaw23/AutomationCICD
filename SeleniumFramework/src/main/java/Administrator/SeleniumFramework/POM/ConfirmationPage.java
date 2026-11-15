package Administrator.SeleniumFramework.POM;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Administrator.SeleniumFramework.AbstractComponent.AbstractComponent;

public class ConfirmationPage extends AbstractComponent{
	
	WebDriver driver;
	
	public ConfirmationPage(WebDriver driver)
	
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	
	@FindBy(css="h1.hero-primary")
	WebElement confirmationText;
	
	public String capture()
	{
		return confirmationText.getText();
	}


	
	

}
