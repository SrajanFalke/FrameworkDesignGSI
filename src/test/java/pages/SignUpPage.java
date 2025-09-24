package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import constant.Browser;
import constant.EnviromentSetup;
import utility.BrowserUtility;
import utility.PropertiesFileSetup;

public class SignUpPage extends BrowserUtility {

	private static final By SINGUPUSER_TEXT_LOCATOR = By.xpath("//div[@class='signup-form']/h2");
	private static final By SINGUP_USER_LOCATOR = By.xpath("//input[@data-qa= 'signup-name']");
	private static final By SINGUP_USEREMAIL_LOCATOR = By.xpath("//input[@data-qa= 'signup-email']");
	private static final By SINGUP_CLICKBUTTON_LOCATOR = By.xpath("//button[@data-qa= 'signup-button']");

	public SignUpPage(WebDriver driver) {
		super(driver);
	}
	
	public String getText() {
		return getVisibleText(SINGUPUSER_TEXT_LOCATOR);
	}

	public void doRegisterWith(String username, String EmailId) {
		
		enterText(SINGUP_USER_LOCATOR, username);
		enterText(SINGUP_USEREMAIL_LOCATOR, EmailId);
		clickOn(SINGUP_CLICKBUTTON_LOCATOR);
	}

}
