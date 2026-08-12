package attribute;

import org.testng.annotations.Test;

public class InvocationCount {

	@Test(invocationCount = 3)
	public void searchTest() {
		System.out.println("Boni");
	}
}
