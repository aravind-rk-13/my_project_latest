package test_script;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.TestNGBase;
import constants.Constants;
import constants.Messages;
import pages.HomePage;
import pages.LoginPage;
import pages.NewsPage;
import utilities.ExcelUtility;

public class NewsTest extends TestNGBase {
	
	public HomePage homePage;
	public NewsPage newsPage;
	
	@Test(description = " Verify home link click ")
	public void verifyHomeLinkClick() throws IOException {
		String usernameValue = ExcelUtility.getStringData(1, 0, Constants.LOGINSHEET);
		String passwordValue = ExcelUtility.getStringData(1, 1, Constants.LOGINSHEET);

		LoginPage loginPage = new LoginPage(driver);
		homePage = loginPage.enterUserName(usernameValue).enterPassword(passwordValue).clickSignInBtn();

		newsPage = homePage.newsLinkClick();
		homePage = newsPage.homeLinkClick();

		String homePageURL = "https://groceryapp.uniqassosiates.com/admin/home";
		String currentPageURL = driver.getCurrentUrl();
		Assert.assertEquals(homePageURL, currentPageURL, Messages.NEWS_ASSERTS_HOME_PAGE_LINK);
	}

	@Test(description = " Verify reset link click ")
	public void verifyResetBtnClick() throws IOException {
		String usernameValue = ExcelUtility.getStringData(1, 0, Constants.LOGINSHEET);
		String passwordValue = ExcelUtility.getStringData(1, 1, Constants.LOGINSHEET);

		LoginPage loginPage = new LoginPage(driver);
		homePage = loginPage.enterUserName(usernameValue).enterPassword(passwordValue).clickSignInBtn();

		newsPage = homePage.newsLinkClick();
		newsPage.resetLinkClick();

		String newsListPageURL = "https://groceryapp.uniqassosiates.com/admin/list-news";
		String currentPageURL = driver.getCurrentUrl();
		Assert.assertEquals(newsListPageURL, currentPageURL, Messages.NEWS_ASSERTS_REFRESH_BUTTON);
	}

	@Test(description = " Verify save news click ", groups = {"smoke"})
	public void verifySaveNews() throws IOException {
		String usernameValue = ExcelUtility.getStringData(1, 0, Constants.LOGINSHEET);
		String passwordValue = ExcelUtility.getStringData(1, 1, Constants.LOGINSHEET);

		LoginPage loginPage = new LoginPage(driver);
		homePage = loginPage.enterUserName(usernameValue).enterPassword(passwordValue).clickSignInBtn();

		newsPage = homePage.newsLinkClick();
		
		// Fluent chaining for the actions on the News Page
		newsPage.newBtnClick().enternewsTextAreaValue("News Add Button test").saveBtnClick();

		boolean isalertDisplayed = newsPage.checkWhetherAlertDisplayed();
		Assert.assertTrue(isalertDisplayed, Messages.NEWS_ASSERTS_SAVE_BUTTON);
	}

	@Test(description = " Verify search news click ", groups = {"smoke"})
	public void verifySearchNews() throws IOException {
		String usernameValue = ExcelUtility.getStringData(1, 0, Constants.LOGINSHEET);
		String passwordValue = ExcelUtility.getStringData(1, 1, Constants.LOGINSHEET);

		LoginPage loginPage = new LoginPage(driver);
		homePage = loginPage.enterUserName(usernameValue).enterPassword(passwordValue).clickSignInBtn();

		String searchString = "News Add Button test";
		newsPage = homePage.newsLinkClick();
		
		// Fluent chaining for the search actions
		newsPage.searchBtnClick().enterSearchInput(searchString).searchActionBtnClick();

		boolean isFirstRowContainsSearchString = newsPage.checkWhetherResultMatched(searchString);
		Assert.assertTrue(isFirstRowContainsSearchString, Messages.NEWS_ASSERTS_SEARCH_BUTTON);
	}
}