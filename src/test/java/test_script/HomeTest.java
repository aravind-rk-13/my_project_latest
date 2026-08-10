package test_script;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.TestNGBase;
import constants.Constants;
import constants.Messages;
import pages.HomePage;
import pages.LoginPage;
import utilities.ExcelUtility;

public class HomeTest extends TestNGBase {

	public HomePage homePage;

	@Test(description = " Verify logout click ", groups = { "smoke" })
	public void verify_logout() throws IOException {
		String usernameValue = ExcelUtility.getStringData(1, 0, Constants.LOGINSHEET);
		String passwordValue = ExcelUtility.getStringData(1, 1, Constants.LOGINSHEET);

		LoginPage loginPage = new LoginPage(driver);
		
		// FIX: Correctly chain the login and save it into the homePage variable
		homePage = loginPage.enterUserName(usernameValue)
                            .enterPassword(passwordValue)
                            .clickSignInBtn();

		// Use the homePage variable (change dropdown() to adminIconClick() if your IDE highlights it in red)
		homePage.adminIconClick(); 
		loginPage = homePage.logoutBtnClick();

		String loginPageURL = "https://groceryapp.uniqassosiates.com/admin/login";
		String currentPageUrl = driver.getCurrentUrl();
		Assert.assertEquals(currentPageUrl, loginPageURL, Messages.HOME_ASSERTS_LOGOUT);
	}
}

//hello