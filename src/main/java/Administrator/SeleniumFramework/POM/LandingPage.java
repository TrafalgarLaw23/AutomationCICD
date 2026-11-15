package Administrator.SeleniumFramework.POM;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Administrator.SeleniumFramework.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
	}
	

	@FindBy(id="login")
	WebElement login;
	
	@FindBy(id="userEmail")
	WebElement email;
	
	@FindBy(id="userPassword")
	WebElement password;

	@FindBy(css= "div[aria-label='Incorrect email or password.']")
	WebElement toast;
	
	
	public void navigateUrl(String url)
	{
		driver.get(url);
	}
	
	public CatalogPage llogin(String uemail, String upassword)
	{
		email.sendKeys(uemail);	//"TejasMathkar@yopmail.com"
		password.sendKeys(upassword); //"Qwerty@123"
		login.click();
		CatalogPage cp=new CatalogPage(driver);
		return cp;
	}
	
	
	public String toastmessage()
	{
		explicitWaitappearElement(toast);
		return toast.getText();
		 
	}

	
	

}
