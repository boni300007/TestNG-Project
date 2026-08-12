package dataProvider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DataProviderExample {

	@DataProvider(name = "loginData")
	public Object[][] getData() {
	    return new Object[][] {
	        {"standard_user", "secret_sauce"},
	        {"locked_out_user", "secret_sauce"},
	        {"problem_user", "secret_sauce"}
	    };
	}

	@Test(dataProvider = "loginData")
	public void loginTest(String username, String password) {
		 WebDriverManager.chromedriver().setup();
         WebDriver driver=new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://www.saucedemo.com/");
         driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
         driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
         driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	    driver.close();
	}
}
