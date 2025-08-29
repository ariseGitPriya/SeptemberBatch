package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Reports {
	
	public static ExtentReports generateReport()
	{
		ExtentSparkReporter htmlreporter = new ExtentSparkReporter("ExtentReports.html");
		ExtentReports reports = new ExtentReports();
		reports.attachReporter(htmlreporter);
		reports.setSystemInfo("version","1.10");
		reports.setSystemInfo("Created By ","Priyanka Jadhav");
		reports.setSystemInfo("Testing Type ","Regression");
		return reports;
		
	}

}
