package pageclasses;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import basepage.BasePage;

public class LoginPage extends BasePage{


public LoginPage(WebDriver driver) {
	super(driver);
}
@FindBy(xpath="//*[@id='usernameField']")
private WebElement usernamebox;
@FindBy(css="#passwordField")
private WebElement passwordbox;
@FindBy(xpath="//button[text()='Login']")
//@FindBy(xpath="//button[text()='Login'")
private WebElement loginbutton;


public void enterusername(String username) {
	
	usernamebox.clear();
	usernamebox.sendKeys(username);
}
public void enterpassword(String password) {
	passwordbox.clear();
	passwordbox.sendKeys(password);
}
public ProfilePage clickloginbutton() {
	loginbutton.click();

	return new ProfilePage(driver);
}







}
