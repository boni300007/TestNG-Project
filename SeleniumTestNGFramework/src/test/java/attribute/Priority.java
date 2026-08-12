package attribute;

import org.testng.annotations.Test;

public class Priority {
	
	// set priority to run test_1 then test_3 then test_2 then test_4 method.
	
	@Test(priority = 1)
	public void test1() {
		System.out.println("test_1");
	}

	@Test(priority = 3)
	public void test2() {
		System.out.println("test_2");
	}
	
	@Test(priority = 2)
	public void test3() {
		System.out.println("test_3");
	}

	@Test(priority = 4)
	public void test4() {
		System.out.println("test_4");
	}
}
