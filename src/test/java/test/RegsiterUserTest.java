package test;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

public class RegsiterUserTest extends TestBase {

	@Test
	public void signupPageTitle() {
		assertEquals(homepage.goToSignUpPage().getText(), "New User Signup!");
	}

	@Test(description = "verify that the user is able to register into the application", groups = { "e2e", "smoke" })
	public void registerwithnewuser() {
		homepage.goToSignUpPage().doRegisterWith("Srajan Falke",
				"Srajan.falke" + System.currentTimeMillis() + "@gmail.com");
	}
}
