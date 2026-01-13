package basepage;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class BasePage {
public WebDriver driver;
public Wait<WebDriver> wait;
WebElement element;
public BasePage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver,this);
}
public void waitForElement(By locator) {
	wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(10))
			.pollingEvery(Duration.ofSeconds(2)).ignoring(NoSuchElementException.class);
	 element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
}
}
