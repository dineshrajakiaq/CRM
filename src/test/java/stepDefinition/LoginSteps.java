package stepDefinition;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import DriverFactory.driverFactory;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	WebDriver driver = driverFactory.getDriver();
	 LoginPage loginPage= new LoginPage(driver);

	@Given("user is on login page")
	public void user_is_on_login_page() {
		loginPage = new LoginPage(driverFactory.getDriver());
		Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
	}

	@When("user enter the email field {string} of user")
	public void user_enter_email(String email) {
		loginPage.enterEmail(email);
	}

	@When("user enter thepassword field {string} of user")
	public void user_enter_password(String password) {
		loginPage.enterPassword(password);
	}

	@When("user click on login button")
	public void user_click_on_login_button() {
		loginPage.clickLogin();
	}

	@Then("to verify the user navigate to dashboard page")
	public void verify_dashboard_page() {
		Assert.assertTrue(loginPage.isLoginSuccessful(), "Login failed: still on the login page");
	}

	@Then("to verify the user remains on login page")
	public void verify_login_page() {
		Assert.assertTrue(loginPage.isStillOnLoginPage(), "Invalid login was accepted");
	}
}
