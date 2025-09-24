package pages;

import org.openqa.selenium.By;

import constant.Browser;
import constant.EnviromentSetup;
import utility.BrowserUtility;
import utility.PropertiesFileSetup;

public class RegisterUserPage extends BrowserUtility {

	private static final By SINGUP_USER_LOCATOR = By.xpath("//input[@data-qa= 'signup-name']");
	private static final By SINGUP_USEREMAIL_LOCATOR = By.xpath("//input[@data-qa= 'signup-email']");
	private static final By SINGUP_CLICKBUTTON_LOCATOR = By.xpath("//button[@data-qa= 'signup-button']");

	public RegisterUserPage(Browser browserName) {
		super(browserName);
		goToUrlSite(PropertiesFileSetup.readProperty(EnviromentSetup.QAENV, "URL"));
		maximizeTheWindows();
	}
	
	public void doRegisterWith(String username, String EmailId ) {
		enterText(SINGUP_USER_LOCATOR, username);
		enterText(SINGUP_USEREMAIL_LOCATOR, EmailId);
		clickOn(SINGUP_CLICKBUTTON_LOCATOR);
	}

}
