package attribute;

import org.testng.annotations.Test;

public class ExpectedExceptions {
	@Test(expectedExceptions = ArithmeticException.class)
	public void divisionTest() {
	    int result = 10 / 0;
	    System.out.println(result);
	}
	@Test(dependsOnMethods = "divisionTest")
	public void test() {
		System.out.println("Boni");
	}
}
