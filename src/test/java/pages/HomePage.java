package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import constant.Browser;
import constant.EnviromentSetup;
import utility.BrowserUtility;
import utility.PropertiesFileSetup;

public class HomePage extends BrowserUtility {

	private static final By LOGIN_SINGUP_BTN_LOCATOR = By.xpath("//a[@href='/login']");

	public HomePage(Browser browserName) {
		super(browserName);
		goToUrlSite(PropertiesFileSetup.readProperty(EnviromentSetup.QAENV, "URL"));
		maximizeTheWindows();
	}

	public HomePage(WebDriver driver) {
		super(driver);
	}

	public SignUpPage goToSignUpPage() {
		clickOn(LOGIN_SINGUP_BTN_LOCATOR);
		return new SignUpPage(getDriver());
	}
}
