package attribute;

import org.testng.annotations.Test;

public class Description {
	@Test(description = "Verify user can login successfully")
	public void loginTest() {
		System.out.println("Boni");
	}
}
