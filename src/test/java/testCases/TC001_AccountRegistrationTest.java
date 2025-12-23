package testCases;

import org.testng.annotations.Test;
import pageObjects.AccountRegistration;
import pageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test(groups={"Regression","Master"})
	public void account_registration()
	{
		logger.info("*********Starting TC001_AccountRegistrationTest***********");
		HomePage hp = new HomePage(driver);
		hp.clickOnMyAccount();
		logger.info("*********Clicked on my account***********");

		hp.clickOnRegister();
		logger.info("*********Clicked on Register***********");

		
		AccountRegistration acc = new AccountRegistration(driver);
		logger.info("*********Providing Customer Details***********");

		
		acc.enterFirstName(randomString().toUpperCase());
		acc.enterLastName(randomString().toUpperCase());
		acc.enterEmail(randomString()+"@gmail.com"); //randomly generated data
		acc.enterTelephone(randomNumber());
		
		String password = randomAlphaNumberic();
		
		acc.enterPassword(password);
		acc.confirmPassword(password);
		acc.selectPrivacy();
		acc.clickOnContinue();
		
		logger.debug("Debug logs");
		
		logger.info("*****************Exexution Completed*********");
	}
	
	
}
