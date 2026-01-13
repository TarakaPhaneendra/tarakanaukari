package pageclasses;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import basepage.BasePage;

public class UploadFilePage extends BasePage{
public UploadFilePage(WebDriver driver) {
	super(driver);
}
@FindBy(id="attachCV")
private WebElement upload;
@FindBy(id="img.nI-gNb-icon-img")
private WebElement logout;
public void uploadResume(String filePath) {
	System.out.println(upload.isDisplayed());
	System.out.println(upload.isEnabled());




	System.out.println(upload.isDisplayed());
	System.out.println(upload.isEnabled());
    upload.sendKeys(filePath);
}


//public void uploadFile(String filepath) throws Exception {
//	Thread.sleep(2000);
//	StringSelection selection = new StringSelection(filepath);
//	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);
//	Actions actions = new Actions(driver);
//	actions.keyDown(Keys.CONTROL).keyDown("v").keyUp("v").keyUp(Keys.CONTROL).perform();;
//	
//}
}
