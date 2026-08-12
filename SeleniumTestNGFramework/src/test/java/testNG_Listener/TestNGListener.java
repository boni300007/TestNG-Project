package testNG_Listener;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestNGListener implements ITestListener {

	public void onTestStart(ITestResult result) {
		System.out.println("*******Test Started : " +result.getName() );
	}
	
	public void onTestSuccess(ITestResult result) {
		System.out.println("*******Test Success : " +result.getName());
	}
	
	public void onTestFailure(ITestResult result) {
		System.out.println("*******Test Success : " +result.getName());
	}
	
	public void onTestSkipped(ITestResult result) {
		System.out.println();
	}
	
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		System.out.println();
	}
	
	public void onStart(ITestContext context) {
		System.out.println();
	}
	
	public void onFinish(ITestContext context) {
		System.out.println();
	}
}
