package attribute;

import org.testng.annotations.Test;

public class TimeOut {
	@Test(timeOut = 5000)
	public void loginTest() {
		System.out.println("TimeOut");
	}
}
