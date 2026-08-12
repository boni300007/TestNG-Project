package attribute;

import org.testng.annotations.Test;

public class DependsOnGroups {
	@Test(groups = "login")
	public void loginTest() {
		int i = 50/0;
		System.out.println(i);
	}

	@Test(dependsOnGroups = "login")
	public void checkoutTest() {
		System.out.println("Login Test method execute");
	}
}
