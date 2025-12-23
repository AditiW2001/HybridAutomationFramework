package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistration extends BasePage{

	public AccountRegistration(WebDriver driver) {
		super(driver);
	}

	
	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement firstname;
	
	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement lastname;
	
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement email;
	
	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement telephone;
	
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement pswd;
	
	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement cnfpswd;
	
	@FindBy(xpath = "//input[@name='agree']")
	WebElement privacy;
	
	@FindBy(xpath = "//input[@value='Continue']")
	WebElement Continue;
	
	
	
	public void enterFirstName(String Fname)
	{
		firstname.sendKeys(Fname);
	}
	
	public void enterLastName(String Lname)
	{
		lastname.sendKeys(Lname);
	}
	
	public void enterEmail(String Email)
	{
		email.sendKeys(Email);
	}
	
	public void enterTelephone(String Tele)
	{
		telephone.sendKeys(Tele);
	}
	
	public void enterPassword(String passwd)
	{
		pswd.sendKeys(passwd);
	}
	
	public void confirmPassword(String cnfpasswd)
	{
		cnfpswd.sendKeys(cnfpasswd);
	}
	
	public void selectPrivacy()
	{
		privacy.click();
	}
	

	public void clickOnContinue()
	{
		Continue.click();
	
	}
}
