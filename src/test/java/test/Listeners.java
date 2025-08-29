package test;

import org.testng.ITestListener;
import org.testng.ITestResult;

import utility.Screenshot;

import zmq.ZError.IOException;

public class Listeners extends BaseTest implements ITestListener{
	
	public  void onTestStart(ITestResult result)
	{
		System.out.println("Test Started : -"+result.getName());
	}
	public  void onTestSuccess(ITestResult result)
	{
		System.out.println("Test Success : -"+result.getName());
	}
	public  void onTestFailure(ITestResult result) 
	{
		System.out.println("Test Failure : -"+result.getName());
		try
		{
			Screenshot.click(driver,result.getName());
		}
		 catch (java.io.IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void onTestSkipped(ITestResult result)
	{
		System.out.println("Test Skipped : -"+result.getName());
	}

}
