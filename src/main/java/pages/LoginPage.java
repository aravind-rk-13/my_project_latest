package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;
import utilities.WaitUtility;

public class LoginPage {
	public WebDriver driver;
	WaitUtility waitUtility=new WaitUtility();
	PageUtility pageUtility=new PageUtility();

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@name='username']")
	WebElement usernameFld;

	public LoginPage enterUserName(String usernameValue) {

//		WebElement usernameFld = driver.findElement(By.xpath("//input[@name='username']"));
//		usernameFld.sendKeys(usernameValue);
		pageUtility.sendDataToElement(usernameFld,usernameValue);
		return this;
	}

	@FindBy(xpath="//input[@name='password']") WebElement passwordFld;
	public LoginPage enterPassword(String passwordValue) {
//		WebElement passwordFld = driver.findElement(By.xpath("//input[@name='password']"));
//		passwordFld.sendKeys(passwordValue);
		pageUtility.sendDataToElement(passwordFld, passwordValue);
		return this;
	}
@FindBy(xpath="//button[@type='submit']") WebElement signinBtn;
	public HomePage clickSignInBtn() {
//		WebElement signinBtn = driver.findElement(By.xpath("//button[@type='submit']"));
		waitUtility.waitUntilClickable(driver, signinBtn);
//		signinBtn.click();
		pageUtility.clickOnElement(signinBtn);
		return new HomePage(driver);
	}
	public HomePage signin() {
		// TODO Auto-generated method stub
		return null;
	}
	public Object enterUserName11(String usernameValue) {
		// TODO Auto-generated method stub
		return null;
	}
	public Object enterUserName1(String usernameValue) {
		// TODO Auto-generated method stub
		return null;
	}
}
/*
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.PageUtility;

public class LoginPage {
	
	public WebDriver driver;
	
	PageUtility pageUtility=new PageUtility();
	public LoginPage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this); 
		
	}
	
@FindBy(xpath="//input[@name='username']")WebElement username; 
	public LoginPage enterusername(String usernameValue) {
		
	//	WebElement   = driver.findElement(By.xpath("//input[@name='username']"));
	//	username.sendKeys(usernameValue);
		pageUtility.sendDataToElement(username, usernameValue);
		return this;
		
	}

@FindBy(xpath="//input[@type='password']")WebElement password; //To reuse this xpath in the code again, Find by is used
	public LoginPage enterpassword(String passwordValue) {
		
		//WebElement password=driver.findElement(By.xpath("//input[@type='password']"));
		//password.sendKeys(passwordValue);
		pageUtility.sendDataToElement(password, passwordValue);
		return this;
		
		
	}
	
@FindBy(xpath="//button[@type='submit']")WebElement signinbtn; 
	public HomePage signin() {
		
		//WebElement signinbtn=driver.findElement(By.xpath("//button[@type='submit']"));
		//signinbtn.click();
		pageUtility.clickOnElement(signinbtn);
		return new HomePage(driver);
		
		
	}
}
*/
