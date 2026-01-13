package testscripts;

import org.testng.annotations.Test;

import basetest.BaseTest;
import pageclasses.LogoutPage;

public class LogoutScript extends BaseTest{
@Test
public void Logout() {
	LogoutPage logoutPage = new LogoutPage(driver);
	logoutPage.openprofile();
	logoutPage.logoutProfile();
}
}
