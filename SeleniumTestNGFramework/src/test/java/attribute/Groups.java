package attribute;

import org.testng.annotations.Test;

public class Groups {

	@Test(groups = "one")
	public void test_1() {
		System.out.println("test_1");
	}
	
	@Test(groups = "two")
	public void test_2() {
		System.out.println("test_2");
	}
	
	@Test(groups = "three")
	public void test_3() {
		System.out.println("test_3");
	}
	
	@Test(groups = "one")
	public void test_11() {
		System.out.println("test_11");
	}
	
	@Test(groups = "two")
	public void test_22() {
		System.out.println("test_22");
	}
	
	@Test(groups = "three")
	public void test_33() {
		System.out.println("test_33");
	}
	
	@Test(groups = "one")
	public void test_111() {
		System.out.println("test_111");
	}
	
	@Test(groups = "two")
	public void test_222() {
		System.out.println("test_222");
	}
	
	@Test(groups = "three")
	public void test_333() {
		System.out.println("test_333");
	}
	
	@Test(groups = {"one", "two"})
	public void test_12() {
		System.out.println("test_12");
	}
	
	@Test(groups = {"two", "three"})
	public void test_23() {
		System.out.println("test_23");
	}
	
	@Test(groups = {"one", "three"})
	public void test_13() {
		System.out.println("test_13");
	}
	
	@Test(groups = {"one", "two", "three"})
	public void test_123() {
		System.out.println("test_123");
	}
}
