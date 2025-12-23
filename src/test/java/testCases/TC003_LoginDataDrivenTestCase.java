package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

/* Scenarios -
 * Data is valid - login pass -  test pass - logout
 * Data is valid - login fail - test fail
 * 
 * 
 * Data is invalid - login pass - test fail - logout
 * Data is invalid - login fail - test pass
 */

public class TC003_LoginDataDrivenTestCase extends BaseClass {

	@Test(dataProvider="LoginData", dataProviderClass = DataProviders.class, groups="Datadriven")  //method name and class name
	public void verify_loginDDT(String email, String pwd, String exp)
	{
		logger.info("********Starting TC003 LoginDataDrivenTestCase**********");

		try {


			//Homepage
			HomePage pg = new HomePage(driver);
			pg.clickOnMyAccount();
			pg.clickOnLogin();
			
			logger.info("********Open Login Page**********");
			//Loginpage
			LoginPage lp = new LoginPage(driver);
			lp.enterEmailId(email);
			lp.enterPassword(pwd);
			lp.clickOnLoginBtn();

			logger.info("********Logged In**********");


			//MyAccountPage
			MyAccountPage myacc = new MyAccountPage(driver);
			boolean PageHeader = myacc.IsMyAccountPageExists();

			if(exp.equalsIgnoreCase("Valid"))
			{
				if(PageHeader == true)
				{
					Assert.assertTrue(true);
					myacc.clickOnMyAcc();
					myacc.clickOnLogout();
				}
				else
				{
					Assert.assertTrue(false);
				}
			}

			if(exp.equalsIgnoreCase("Invalid"))
			{
				if(PageHeader == true)
				{
					Assert.assertTrue(false);
					myacc.clickOnMyAcc();
					myacc.clickOnLogout();
				}
				else
				{
					Assert.assertTrue(true);
				}
			}
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("****LoginDataDrivenTestCase Completed***********");

	}

}
