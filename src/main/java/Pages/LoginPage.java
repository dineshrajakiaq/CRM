package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import utilities.Constants;
import utilities.Elementutils;

public class LoginPage {

	// Verify these in DevTools (Inspect) and replace with the exact id/name values
	private final By username = By.xpath("//input[@placeholder='Enter email']");
	private final By password = By.xpath("//input[@placeholder='Enter password']");
	private final By loginButton =By.xpath("//button[text()=\"Log In\"]");

	private final WebDriver driver;
	private final Elementutils elements;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.elements = new Elementutils(driver);
	}

	public boolean isLoginPageDisplayed() {
		return elements.isDisplayed(password);
	}

	public void enterEmail(String email) {
		elements.sendKeys(username, email);
	}

	public void enterPassword(String pass) {
		elements.sendKeys(password, pass);
	}

	public void clickLogin() {
		elements.click(loginButton);
	}

	// True when the password field disappears, i.e. login succeeded
	public boolean isLoginSuccessful() {
		return passwordGoneWithin(Constants.EXPLICIT_WAIT);
	}

	// True when the password field is still there after a short wait
	public boolean isStillOnLoginPage() {
		return !passwordGoneWithin(Constants.SHORT_WAIT);
	}

	private boolean passwordGoneWithin(int seconds) {
		try {
			return new WebDriverWait(driver, Duration.ofSeconds(seconds))
					.until(ExpectedConditions.invisibilityOfElementLocated(password));
		} catch (TimeoutException e) {
			return false;
		}
	}
}
