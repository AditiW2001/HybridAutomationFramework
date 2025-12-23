package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass {

	@Test(groups={"Sanity","Master"})
	public void verify_login()
	{
		logger.info("********Starting Login Test**********");
		
		try {
		//Homepage
		HomePage pg = new HomePage(driver);
		pg.clickOnMyAccount();
		pg.clickOnLogin();
		
		logger.info("********Open Login Page**********");
		
		//Loginpage
		LoginPage lp = new LoginPage(driver);
		lp.enterEmailId(p.getProperty("email"));
		lp.enterPassword(p.getProperty("password"));
	    lp.clickOnLoginBtn();
	    
		logger.info("********Logged In**********");

		
	    //MyAccountPage
	    MyAccountPage myacc = new MyAccountPage(driver);
	    
        logger.info("**************Verifying Title and Heading***********");

	    String actualTitle = myacc.getPageTitle();
        logger.info("Page Title after login: " + actualTitle);
        System.out.println("Page Title after login: " + actualTitle);

        Assert.assertEquals(actualTitle, "My Account", "Page title does not match!");
        
	    boolean PageHeader = myacc.IsMyAccountPageExists();
	    Assert.assertTrue(PageHeader);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("****Login Test Completed***********");
	}
	
}
