package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement EmailID;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement Password;

	@FindBy(xpath = "//input[@value='Login']")
	WebElement LoginBtn;

	public void enterEmailId(String email)
	{
		EmailID.sendKeys(email);
	}

	public void enterPassword(String pwd)
	{
		Password.sendKeys(pwd);
	}

	public void clickOnLoginBtn()
	{
		LoginBtn.click();
	}




}
