package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;
import utilities.WaitUtility;

public class NewsPage {
	public WebDriver driver;
	WaitUtility waitUtility = new WaitUtility();
	PageUtility pageUtility=new PageUtility();

	public NewsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Home")
	WebElement homeLink;

	public HomePage homeLinkClick() {
		waitUtility.waitUntilClickable(driver, homeLink);
		pageUtility.clickOnElement(homeLink);
		return new HomePage(driver);
	}

	@FindBy(linkText = "Reset")
	WebElement resetLink;

	public NewsPage resetLinkClick() {
		waitUtility.waitUntilClickable(driver, resetLink);
		pageUtility.clickOnElement(resetLink);
		return this;
	}

	@FindBy(xpath = "//a[@class='btn btn-rounded btn-danger']")
	WebElement newBtn;

	public NewsPage newBtnClick() {
		waitUtility.waitUntilClickable(driver, newBtn);
		pageUtility.clickOnElement(newBtn);
		return this;
	}

	@FindBy(xpath = "//textarea[@id='news']")
	WebElement newsTextArea;

	public NewsPage enternewsTextAreaValue(String newsText) {
		waitUtility.waitUntilElementIsVisible(driver, newsTextArea);
		pageUtility.sendDataToElement(newsTextArea, newsText);
		return this;
	}

	@FindBy(xpath = "//button[@class='btn btn-danger']")
	WebElement saveBtn;

	public NewsPage saveBtnClick() {
		waitUtility.waitUntilClickable(driver, saveBtn);
		pageUtility.clickOnElement(saveBtn);
		return this;
	}

	@FindBy(xpath = "//a[@class='btn btn-rounded btn-primary']")
	WebElement searchBtn;

	public NewsPage searchBtnClick() {
		waitUtility.waitUntilClickable(driver, searchBtn);
		pageUtility.clickOnElement(searchBtn);
		return this;
	}

	@FindBy(xpath = "//input[@name='un']")
	WebElement searchInputFld;

	public NewsPage enterSearchInput(String searchString) {
		waitUtility.waitUntilElementIsVisible(driver, searchInputFld);
		pageUtility.sendDataToElement(searchInputFld, searchString);
		return this;
	}

	@FindBy(xpath = "//button[@name='Search']")
	WebElement searchActionBtn;

	public NewsPage searchActionBtnClick() {
		waitUtility.waitUntilClickable(driver, searchActionBtn);
		pageUtility.clickOnElement(searchActionBtn);
		return this;
	}

	@FindBy(xpath = "//div[@class='alert alert-success alert-dismissible']")
	WebElement successDiv;

	public boolean checkWhetherAlertDisplayed() {
		waitUtility.waitUntilElementIsVisible(driver, successDiv);
		return successDiv.isDisplayed();
	}

	@FindBy(xpath = "//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]")
	WebElement newsTableFirstRow;

	public boolean checkWhetherResultMatched(String searchString) {
		waitUtility.waitUntilElementIsVisible(driver, newsTableFirstRow);
		String result1 = newsTableFirstRow.getText();
		return result1.contains(searchString);
	}
}