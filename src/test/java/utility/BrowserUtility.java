package utility;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import constant.Browser;

public abstract class BrowserUtility {
	ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	ThreadLocal<WebDriverWait> wait = new ThreadLocal<WebDriverWait>();

	public WebDriver getDriver() {
		return driver.get();
	}

	public BrowserUtility(WebDriver driver) {
		super();
		this.driver.set(driver);
	}

	public BrowserUtility(Browser browserName) {
		if (browserName == Browser.CHROME) {
			driver.set(new ChromeDriver());
		} else if (browserName == Browser.FIREFOX) {
			driver.set(new FirefoxDriver());
		} else if (browserName == Browser.EDGE) {
			driver.set(new EdgeDriver());
		} else {
			System.err.println("No browser is in the list");
		}
	}

	public void goToUrlSite(String url) {
//		logger.info("Url is loading " + url);
		driver.get().get(url);
	}

	public void maximizeTheWindows() {
//		logger.info("Windows is Maximizing ");
		driver.get().manage().window().maximize();
	}

	public void enterText(By locator, String texttoEnter) {
		WebElement element = driver.get().findElement(locator);
//		logger.info("Locator is found for " + texttoEnter);
		element.sendKeys(texttoEnter);
	}

	public void clickOn(By Locator) {
//		logger.info("Clicking on this Locator " + Locator);
		WebElement element = driver.get().findElement(Locator);
		element.click();
	}

	public String getVisibleText(By Locator) {

		WebElement element = driver.get().findElement(Locator);
		return element.getText();
	}

	public void selectCalendar(By Locator, String text) {
		WebElement element = driver.get().findElement(Locator);
		element.click();
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}

	public void quit() {
		driver.get().quit();
	}
}
