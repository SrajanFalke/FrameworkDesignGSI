package test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;

import constant.Browser;
import pages.HomePage;
import pages.SignUpPage;

public class TestBase {

	HomePage homepage;

	@BeforeMethod(description = "The Browser is navigating the page to Application page")
	public void setUp() {
//		logger.info("navigate to the homepage with the browser");
		homepage = new HomePage(Browser.CHROME);
	}

	@AfterMethod(description = "Tear Down the browser")
	public void tearDown() {
//		logger.info("Close the browser session");
		homepage.quit();
	}
}
