package testscripts;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import basetest.BaseTest;
import pageclasses.ProfilePage;
import pageclasses.UploadFilePage;

public class ProfileScript extends BaseTest {
	
	@Test
	public void profile() {
		
	
		ProfilePage profilePage = new ProfilePage(driver);
		UploadFilePage uploadFilePage = profilePage.clickviewprofile();
	//	driver.findElement(By.xpath("(//input[@type='file'])[1]")).sendKeys(System.getProperty("user.dir")+prop.getProperty("filepath"));

	}

}
