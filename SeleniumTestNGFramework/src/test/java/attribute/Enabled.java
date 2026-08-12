package attribute;

import org.testng.annotations.Test;

public class Enabled {
	// Execute only test_3 method. and disable other three method.

	@Test(enabled = false)
	public void test1() {
		System.out.println("test_1");
	}

	@Test(enabled = false)
	public void test2() {
		System.out.println("test_2");
	}

	@Test(enabled = true)
	public void test3() {
		System.out.println("test_3");
	}

	@Test(enabled = false)
	public void test4() {
		System.out.println("test_4");
	}
}
