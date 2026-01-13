package pageclasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import basepage.BasePage;

public class LogoutPage extends BasePage{
	public LogoutPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(css="img.nI-gNb-icon-img")
	private WebElement profile;
	
	@FindBy(css="a[title='Logout']")
	private WebElement logout;
	public void openprofile() {
		profile.click();
	}
	
	public void logoutProfile() {
		logout.click();
	}
	
	
	
}
