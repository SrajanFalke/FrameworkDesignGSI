package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import constant.Browser;
import constant.EnviromentSetup;
import utility.BrowserUtility;
import utility.PropertiesFileSetup;

public class NavigateToSignUpFillFormPage extends BrowserUtility {

	private static final By SINGUP_RADIOBUTTON_LOCATOR = By.xpath("//input[@id='id_gender1']");
	private static final By SINGUP_PASSWORD_LOCATOR = By.xpath("//input[@id='password']");
	private static final By CALENDAR_DAYS_LOCATOR = By.xpath("//select[@id='days']");
	private static final By CALENDAR_MONTH_LOCATOR = By.xpath("//select[@id='months']");
	private static final By CALENDAR_YEARS_LOCATOR = By.xpath("//select[@id='years']");
	private static final By NEWSLETTER_RADIOBTN_LOCATOR = By.xpath("//input[@id='newsletter']");
	private static final By RECIVIED_RADIOBTN_LOCATOR = By.xpath("//input[@id='optin']");
	private static final By ADDRESS_FIRSTNAME_LOCATOR = By.xpath("//input[@id='first_name']");
	private static final By ADDRESS_LASTNAME_LOCATOR = By.xpath("//input[@id='last_name']");
	private static final By ADDRESS_COMPANY_LOCATOR = By.xpath("//input[@id='company']");
	private static final By ADDRESS_FILL_LOCATOR = By.xpath("//input[@id='address1']");
	private static final By COUNTRY_LOCATOR = By.xpath("//select[@id='country']");
	private static final By STATE_LOCATOR = By.xpath("//input[@id='state']");
	private static final By CITY_LOCATOR = By.xpath("//input[@id='city']");
	private static final By ZIPCODE_LOCATOR = By.xpath("//input[@id='zipcode']");
	private static final By MOBILE_NUMBER_LOCATOR = By.xpath("//input[@id='mobile_number']");

	public NavigateToSignUpFillFormPage(WebDriver driver) {
		super(driver);
	}

	public void doFillSignUpForm(String passwordText, String days, String months, String years) {
		clickOn(SINGUP_RADIOBUTTON_LOCATOR);
		enterText(SINGUP_PASSWORD_LOCATOR, passwordText);
		selectCalendar(CALENDAR_DAYS_LOCATOR, days);
		selectCalendar(CALENDAR_MONTH_LOCATOR, months);
		selectCalendar(CALENDAR_YEARS_LOCATOR, years);
	}

}
