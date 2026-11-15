package Administrator.SeleniumFramework;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import Administrator.SeleniumFramework.POM.LandingPage;
import Administrator.SeleniumFramework.TestComponent.BaseTest;

public class TestCase2 extends BaseTest {

	@Test
	public void placeOrder() throws IOException {

		LandingPage lp = launchApp();
		lp.globalWait();
		lp.llogin("TejasMathkar@yopmail.com", "Qwerty@12");
		System.out.println(lp.toastmessage());
		Assert.assertEquals(lp.toastmessage(), "Incorrect email or password.");
		browserClose();

	}

	@Test
	public void Checkerror() throws IOException {

		LandingPage lp = launchApp();
		lp.globalWait();
		lp.llogin("TejasMathkar@yopmail.com", "Qwerty@12");
		System.out.println(lp.toastmessage());
		Assert.assertEquals(lp.toastmessage(), "Incorrect email or password.");
		browserClose();

	}
}
