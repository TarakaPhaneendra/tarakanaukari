package pageclasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import basepage.BasePage;

public class ProfilePage extends BasePage{
public ProfilePage(WebDriver driver) {
	super(driver);
}
@FindBy(linkText="View profile")
private WebElement viewprofile;


public UploadFilePage clickviewprofile() {
	viewprofile.click();
	return new UploadFilePage(driver);
}

//public UploadFilePage clickuploadfile() {
//	//uploadfile.click();
//	viewprofile.click();
//	return new UploadFilePage(driver);
//}
}
