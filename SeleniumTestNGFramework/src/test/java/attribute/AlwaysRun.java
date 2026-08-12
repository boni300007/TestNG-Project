package attribute;

import org.testng.annotations.Test;

public class AlwaysRun {
	
	@Test(alwaysRun = true)
	public void logoutTest() {
		System.out.println("Boni");
	}
	
	@Test()
	public void test_1() {
		System.out.println("Test_1");
	}
	@Test()
	public void test_2() {
		System.out.println("Test_2");
	}

}
