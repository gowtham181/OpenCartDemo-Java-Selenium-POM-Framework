package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import testBase.basePage;

public class HomePage extends basePage{

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	//@FindBy(xpath="//span[normalize-space()=\"My Account\"]") WebElement lnkMyAccount;
	@FindBy(xpath="//a[@class=\"btn btn-black navbar-btn\"]") WebElement lnkRegister;
	
	/*public void clickMyAccount()
	{
		lnkMyAccount.click();
	}*/
	
	public void clickRegister()
	{
		lnkRegister.click();
	}
}
