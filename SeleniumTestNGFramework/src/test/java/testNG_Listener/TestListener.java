package testNG_Listener;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.util.Assert;

@Listeners(testNG_Listener.TestNGListener.class)
public class TestListener {

	@Test
	public void test1() {
		System.out.println("Test Start");
	}
	@Test
	public void test2() {
		System.out.println(10/0);
	}
}
