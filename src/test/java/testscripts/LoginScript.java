package testscripts;

import org.testng.annotations.Test;

import basetest.BaseTest;
import pageclasses.LoginPage;
import pageclasses.ProfilePage;

public class LoginScript extends BaseTest{


	    @Test
	    public void login() {
	    	 LoginPage loginPage = new LoginPage(driver); 
	    	//System.out.println(loginPage.pratext());
	        loginPage.enterusername(prop.getProperty("username"));
	        loginPage.enterpassword(prop.getProperty("password"));
	       ProfilePage  profilePage = loginPage.clickloginbutton();
	    //   Assert.assertEquals(false, true);
	      
	    }

}
