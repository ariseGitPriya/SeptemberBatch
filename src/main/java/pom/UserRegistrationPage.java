 package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class UserRegistrationPage {
	
      @FindBy(xpath="//a[@href='/login']")private WebElement login;	
      @FindBy(xpath="//div[@class='signup-form']//h2")private WebElement newusersignuptext;
      @FindBy(xpath="//input[@placeholder='Name']")private WebElement newUserName;
      @FindBy(xpath="(//input[@placeholder='Email Address'])[2]")private WebElement newUserEmailAddress;
      @FindBy(xpath="//button[text()='Signup']")private WebElement newuserSignUpButton;
      @FindBy(xpath="(//div[@class='login-form']//b)[1]")private WebElement accountInfoText;
      @FindBy(xpath="//input[@id='id_gender2']")private WebElement gender;
      @FindBy(xpath="//input[@id='password']")private WebElement passward;
      @FindBy(xpath="//select[@id='days']")private WebElement day;
      @FindBy(xpath="//select[@id='months']")private WebElement month;
      @FindBy(xpath="//select[@id='years']")private WebElement year;
      @FindBy(xpath="//input[@name='newsletter']")private WebElement newsletter;
      @FindBy(xpath="//input[@name='first_name']")private WebElement firstname;
      @FindBy(xpath="//input[@id='last_name']")private WebElement lastname;
      @FindBy(xpath="//input[@name='company']")private WebElement companyname;
      @FindBy(xpath="//input[@id='address1']")private WebElement address1;
      @FindBy(xpath="//input[@name='address2']")private WebElement address2;
      @FindBy(xpath="//select[@name='country']")private WebElement country;
      @FindBy(xpath="//input[@id='state']")private WebElement statename;
      @FindBy(xpath="//input[@id='city']")private WebElement cityname;
      @FindBy(xpath="//input[@name='zipcode']")private WebElement zipcode;
      @FindBy(xpath="//input[@id='mobile_number']")private WebElement mobileNumber;
      @FindBy(xpath="//button[text()='Create Account']")private WebElement createAccountButton;
      @FindBy(xpath="//div[@class='col-sm-9 col-sm-offset-1']//b")private WebElement accountCreatedText;
      @FindBy(xpath="//a[text()='Continue']")private WebElement continueButton;
      @FindBy(xpath="(//div[@class='col-sm-8']//li//a)[10]")private WebElement textofloginusername;
      @FindBy(xpath="//a[@href='/delete_account']")private WebElement deleteAccountButton;
      @FindBy(xpath="//div[@class='col-sm-9 col-sm-offset-1']//b")private WebElement accountDeletedText;
      @FindBy(xpath="//a[text()='Continue']")private WebElement deleteAndContinueButton;
      
      public UserRegistrationPage(WebDriver driver)
      {
    	  PageFactory.initElements(driver,this);
      }
      
      public void clickOnLogin()
      {
    	  login.click(); 
      }
      public String getTextOfNewUserSignUpText()
      {
    	 return  newusersignuptext.getText();
      }
      public void enterNewUserName()
      {
    	  newUserName.sendKeys("Priyanka");
      }
      public void enterNewUserEmailAddress()
      {
    	  newUserEmailAddress.sendKeys("priyankasky33@gmail.com"); 
      }
      public void clickOnNewUserSignUpButton()
      {
    	  newuserSignUpButton.click();
      }
      public String getAccountInfoText()
      {
    	 return accountInfoText.getText();
      }
      public void clickOnGender()
      {
    	  gender.click();
      }
      public void enterPassward()
      {
    	  passward.sendKeys("Princess");
      }
      public void selectDayFromDropDown()
      {
    	  Select select = new Select(day);
    	  select.selectByValue("20");
      }
      public void selectMonthFromDropDown()
      {
    	  Select select = new Select(month);
    	  select.selectByValue("7");
      }
      public void selectYearFromDropDown()
      {
    	  Select select = new Select(year);
    	  select.selectByVisibleText("1995");
      }
      public void clickOnSignUpForNewsLetter()
      {
    	  newsletter.click();
      }
      public void enterFirstName()
      {
    	  firstname.sendKeys("Priyanka");
      }
      public void enterLastName()
      {
    	  lastname.sendKeys("Jadhav");
      }
      public void enterCompanyName()
      {
    	  companyname.sendKeys("MasterCard");  
      }
      public void enterAddress1()
      {
    	  address1.sendKeys("Hinjawadi"); 
      }
      public void enterAddress2()
      {
    	  address2.sendKeys("Hinjawadi"); 
      }
      public void selectCountryFromDropDown()
      {
    	  Select select = new Select(country);
    	  select.selectByVisibleText("India");
      }
      public void enterStateName()
      {
    	  statename.sendKeys("Maharastra");
      }
      public void enterCityName()
      {
    	  cityname.sendKeys("pune");
      }
      public void enterZipCode()
      {
    	  zipcode.sendKeys("453234");
      }
      public void enterMobileNumber()
      {
    	  mobileNumber.sendKeys("4563764587");
      }
      public void clickOnCreateAccountButton()
      {
    	  createAccountButton.click();
      }
      public String getAccountCreatedText()
      {
    	 return accountCreatedText.getText(); 
      }
      public void clickOnContinueButton()
      {
    	  continueButton.click();
      }
      public String gettextofloginUserName()
      {
    	  return textofloginusername.getText();
      }
      public void clickOnDeleteAccountButton()
      {
    	  deleteAccountButton.click();
      }
      public String getAccountDeletedText()
      {
    	 return accountDeletedText.getText();
      }
      public void clickOnDeleteAndContinueButton()
      {
    	  deleteAndContinueButton.click();
      }
      
      
      
      

}
