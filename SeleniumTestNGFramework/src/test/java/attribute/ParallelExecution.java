package attribute;

import org.testng.annotations.Test;

public class ParallelExecution {
	@Test
	public void test_1() {
		System.out.println("This is test_1 | " + Thread.currentThread().threadId());
	}
	
	@Test
	public void test_2() {
		System.out.println("This is test_2 | " + Thread.currentThread().threadId());
	}
	
	@Test
	public void test_3() {
		System.out.println("This is test_3 | " + Thread.currentThread().threadId());
	}
}
