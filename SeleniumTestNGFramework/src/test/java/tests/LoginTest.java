package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	 @Test(priority=1)

	    public void validLogin(){

	        LoginPage page=new LoginPage(driver);

	        page.login("standard_user","secret_sauce");

	        System.out.println("Valid Login");

	    }

	    @Test(priority=2)

	    public void invalidLogin(){

	        LoginPage page=new LoginPage(driver);

	        page.login("abc","123");

	        System.out.println("Invalid Login");

	    }

}
