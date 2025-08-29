package test;

import org.testng.Assert;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import pojo.LaunchBrowser;
import pom.UserRegistrationPage;
import utility.Reports;

@Listeners(test.Listeners.class)
public class UserRegisrationTest extends BaseTest implements ITestListener{
	
	ExtentReports extentreport; 
	ExtentTest test;
	
	@BeforeTest
	public void addTestResult()
	{
		extentreport=Reports.generateReport();
	}
	@BeforeMethod
	public void openApplication()
	{
		driver=LaunchBrowser.chrome();
	}
	@Test
	public void verifyThatHomePageIsVisibleSuccessfully()
	{
		test=extentreport.createTest("verifyThatHomePageIsVisibleSuccessfully");
		Assert.assertEquals(driver.getTitle(),"Automation Exercise");
	}
	@Test
	public void verifyNewUserSignUpIsVisible()
	{
		test=extentreport.createTest("verifyNewUserSignUpIsVisible");
		UserRegistrationPage userregistrationpage = new UserRegistrationPage(driver);
		userregistrationpage.clickOnLogin();
		Assert.assertTrue(userregistrationpage.getTextOfNewUserSignUpText().contains("New User Signup!"));
			
	}
	@Test
	public void verifyEnterAccountInformationIsVisible()
	{
		test=extentreport.createTest("verifyEnterAccountInformationIsVisible");
		UserRegistrationPage userregistrationpage = new UserRegistrationPage(driver);
		userregistrationpage.clickOnLogin();
		userregistrationpage.enterNewUserName();
		userregistrationpage.enterNewUserEmailAddress();
		userregistrationpage.clickOnNewUserSignUpButton();
		Assert.assertTrue(userregistrationpage.getAccountInfoText().contains("ENTER ACCOUNT INFORMATION"));
	}
	@Test
	public void verfyAccountCreatedIsVisible()
	{
		test=extentreport.createTest("verfyAccountCreatedIsVisible");
		UserRegistrationPage userregistrationpage = new UserRegistrationPage(driver);
		userregistrationpage.clickOnLogin();
		userregistrationpage.enterNewUserName();
		userregistrationpage.enterNewUserEmailAddress();
		userregistrationpage.clickOnNewUserSignUpButton();
		userregistrationpage.clickOnGender();
		userregistrationpage.enterPassward();
		userregistrationpage.selectDayFromDropDown();
		userregistrationpage.selectMonthFromDropDown();
		userregistrationpage.selectYearFromDropDown();
		userregistrationpage.clickOnSignUpForNewsLetter();
		userregistrationpage.enterFirstName();
		userregistrationpage.enterLastName();
		userregistrationpage.enterAddress1();
		userregistrationpage.enterAddress2();
		userregistrationpage.selectCountryFromDropDown();
		userregistrationpage.enterStateName();
		userregistrationpage.enterCityName();
		userregistrationpage.enterZipCode();
		userregistrationpage.enterMobileNumber();
		userregistrationpage.clickOnCreateAccountButton();
		System.out.println(userregistrationpage.getAccountCreatedText());
		Assert.assertTrue(userregistrationpage.getAccountCreatedText().contains("ACCOUNT CREATED"));
		userregistrationpage.clickOnContinueButton();
		System.out.println(userregistrationpage.gettextofloginUserName());
		userregistrationpage.clickOnDeleteAccountButton();
		System.out.println(userregistrationpage.getAccountDeletedText());
		Assert.assertEquals(userregistrationpage.getAccountDeletedText(),"ACCOUNT DELETED!");
		userregistrationpage.clickOnDeleteAndContinueButton();
			
	}
		
	
	@AfterMethod
	public void addTestStatus(ITestResult result)
	{
		if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS,result.getName());
		}
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, result.getName());
		}
		if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP,result.getName());
		}
	}
	@AfterTest
	public void publishReport()
	{
		extentreport.flush();
	}
	
	
	
}
