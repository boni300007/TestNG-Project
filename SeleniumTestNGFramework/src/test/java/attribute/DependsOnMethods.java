package attribute;

import org.testng.annotations.Test;

public class DependsOnMethods {

	@Test
	public void loginTest() {
		int i = 10/0;
		System.out.println(i);
	}

	@Test(dependsOnMethods = "loginTest")
	public void checkoutTest() {
		System.out.println("Login Test method execute");
	}
	
}
