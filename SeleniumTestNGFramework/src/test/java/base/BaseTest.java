package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import utils.DriverFactory;

public class BaseTest {
	public WebDriver driver;

    @BeforeSuite
    public void beforeSuite() {

        System.out.println("===== Before Suite =====");
        System.out.println("Read Config File");
        System.out.println("Start Report");

    }

    @BeforeTest
    public void beforeTest() {

        System.out.println("===== Before Test =====");

        driver=DriverFactory.getDriver();

    }

    @BeforeClass
    public void beforeClass() {

        System.out.println("===== Before Class =====");

        driver.get("https://www.saucedemo.com");

    }

    @BeforeMethod
    public void beforeMethod() {

        System.out.println("===== Before Method =====");

        //Login

    }

    @AfterMethod
    public void afterMethod() {

        System.out.println("===== After Method =====");

        //Logout

    }

    @AfterClass
    public void afterClass() {

        System.out.println("===== After Class =====");

        driver.quit();

    }

    @AfterTest
    public void afterTest() {

        System.out.println("===== After Test =====");

        System.out.println("Generate Report");

    }

    @AfterSuite
    public void afterSuite() {

        System.out.println("===== After Suite =====");

        System.out.println("Close Report");

    }
}
