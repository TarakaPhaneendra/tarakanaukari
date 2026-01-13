package testscripts;

import org.testng.annotations.Test;

import basetest.BaseTest;
import pageclasses.UploadFilePage;

public class UploadFileScript extends BaseTest {
@Test//(timeOut=2000, invocationCount=5)
public void fileupload() throws Exception {
	UploadFilePage uploadFilePage = new UploadFilePage(driver);
	//driver.findElement(By.id("#attachCV")).sendKeys(System.getProperty("user.dir")+prop.getProperty("filepath"));

	String Filepath = System.getProperty("user.dir")+prop.getProperty("filepath");
	System.out.println(System.getProperty("user.dir")+prop.getProperty("filepath"));
	Thread.sleep(500);
	 uploadFilePage.uploadResume(Filepath);
	//driver.findElement(By.xpath("(//input[@type='file'])[1]")).sendKeys(System.getProperty("user.dir")+prop.getProperty("filepath"));
//	filepath = \\testData\\Ande_Taraka_Phaneendra_9494183235.pdf
}
}
