package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.AccountRegisterationPages;
import testBase.basePage;

public class TC001_AccountRegister{

	public WebDriver driver;
	
	@BeforeClass
	public void setup()
	{
		driver=new ChromeDriver();
		//driver.manage().deleteAllCookies(); //it will skip the cookies page like  cloudfare, iamnotrobot,...
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.opencart.com/");
		driver.manage().window().maximize();
	
		
	}
	@AfterClass(alwaysRun = true)
	public void teardown() {

	    if (driver != null) {
	        try 
	        {
	            driver.quit();
	        } 
	        
	        catch (Exception e) 
	        {
	            System.out.println("Browser session already closed.");
	        }
	    }
	}
	
	@Test
	public void verify_account_registeration() 
	{
		HomePage hp=new HomePage(driver);
		
		hp.clickRegister();
		
		 System.out.println("Registration URL: "+ driver.getCurrentUrl());

		    System.out.println("Page Title: "+ driver.getTitle());

		
		AccountRegisterationPages accregpage=new AccountRegisterationPages(driver);
		accregpage.setUserName("Hrithu");
		accregpage.setFirstName("Hrithvika");
		accregpage.setLastName("PM");
		accregpage.setEmail("hpm@gmail.com");
		accregpage.setPassword("hpm@123");
		
		accregpage.selectCountry("90");
		//accregpage.setPhone("56564566");
		
		//accregpage.setPrivacyPolicy();
		accregpage.clickRegister();
		
		
		String confmsg=accregpage.getConfirmationMsg();
		//Assert.assertEquals(confmsg, "Welcome to OpenCart, your account has been created");
		System.out.println(confmsg);
		
		
		/*String alertMessage = accregpage.getAlerMsg();
		System.out.println("Alert Message: " + alertMessage);*/
		
		accregpage.captureScreenshot("FailedSnap");
		
	}
}
