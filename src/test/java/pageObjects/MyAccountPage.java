package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage{

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//h2[text()='My Account']")
	WebElement PageHeading; 
	
	public boolean IsMyAccountPageExists()
	{
		try {
		return (PageHeading.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public String getPageTitle() {
	    return driver.getTitle();
	}
	
	@FindBy(xpath = "//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Logout']")
	WebElement Logout;
	
	public void clickOnLogout()
	{
		Logout.click();
	}
	
	@FindBy(xpath = "//span[normalize-space()='My Account']")
	WebElement MyAcc;
	
	public void clickOnMyAcc()
	{
		MyAcc.click();
	}
	
}

