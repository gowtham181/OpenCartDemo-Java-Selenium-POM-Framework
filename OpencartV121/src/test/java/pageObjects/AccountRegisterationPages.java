package pageObjects;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import testBase.basePage;

public class AccountRegisterationPages extends basePage {

	 WebDriverWait wait;
	public AccountRegisterationPages(WebDriver driver) {
		super(driver);
		wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		// TODO Auto-generated constructor stub
	}
	
	
	@FindBy(xpath="//input[@id=\"input-username\"]") WebElement txtUserName;
	@FindBy(xpath="//input[@placeholder='First Name']") WebElement txtboxFirstName;
	@FindBy(xpath="//input[@placeholder='Last Name']") WebElement txtboxLastName;
	@FindBy(xpath="//input[@placeholder='E-Mail']") WebElement txtboxEmail;
	
	@FindBy(xpath="//select[@id=\"input-country\"]") WebElement DropDownCountry;
						
	@FindBy(xpath="//input[@id=\"input-password\"]") WebElement txtboxPassword;
						
	@FindBy(xpath="//button[@class=\"btn btn-primary btn-lg hidden-xs\"]") WebElement RegisterButton;
	@FindBy(xpath="//h3[normalize-space()=\"Welcome to OpenCart, your account has been created\"]") WebElement txtboxConfirmation;
	@FindBy(xpath="//div[@class=\"alert alert-danger\"]") WebElement alerMsg;
	
	
	public void setUserName(String UName)
	{
		txtUserName.sendKeys(UName);
	}
	public void setFirstName(String FName)
	{
		txtboxFirstName.sendKeys(FName);
	}
	public void setLastName(String LName)
	{
		txtboxLastName.sendKeys(LName);
	}
	public void setEmail(String email)
	{
		txtboxEmail.sendKeys(email);
	}

	public void selectCountry(String country)
	{
		Select sel=new Select(DropDownCountry);
		sel.selectByValue(country);
	}
	
	public void setPassword(String pwd)
	{
		txtboxPassword.sendKeys(pwd);
	}
	
	public void clickRegister()
	{
		RegisterButton.click();
	}

	/* public String getConfirmationMsg() {
	        return wait.until(
	            ExpectedConditions.visibilityOf(txtboxConfirmation)
	        ).getText();
	    }
*/
	    // Get registration error message
	 public String getAlerMsg()
	 {
	     wait.until(ExpectedConditions.visibilityOf(alerMsg));
	     return alerMsg.getText();
	 }
}
