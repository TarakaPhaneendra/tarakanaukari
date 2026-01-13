package basetest;

import java.io.File;
import java.io.FileReader;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseTest {
	
	public static WebDriver driver;
	public  static  Properties prop = new Properties();	
	public  Logger logger = LogManager.getLogger(this.getClass());
	@Parameters({"browser","environment"})
	@BeforeSuite(alwaysRun=true)
	public void setUp(String browser,@Optional("chrome")String environment) throws Exception {
		FileReader file = new FileReader(".//src//test//java//resources//config.properties");	
		prop.load(file);
		switch(browser.toLowerCase()) {
			case "chrome": driver = new ChromeDriver();
		}
		
		driver.get(prop.getProperty("url"));
		logger.info("url executed successfully");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


		
	}

	@AfterSuite
	public void tearDown() {
//driver.close();
	}
	
	public String captureScreen(String tname) {
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot)driver;
		File sourcefile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		String targetfilepath = System.getProperty("user.dir")+ "/Screenshots/"+ tname + "_" + timestamp + ".png";
		File targetfile = new File(targetfilepath);
		try {
			//sourcefile.renameTo(targetfile);
			FileUtils.copyFile(sourcefile, targetfile);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return targetfilepath;
	}
}
