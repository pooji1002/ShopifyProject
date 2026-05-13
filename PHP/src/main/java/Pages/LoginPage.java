package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ConfigProperties;

public class LoginPage {

	WebDriver driver;
	WebDriverWait wait;
	ConfigProperties config;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		config = new ConfigProperties();
	}

	@FindBy(xpath="//a[contains(@href,'login')]")
	WebElement loginButton;

	@FindBy(id="email")
	WebElement email;

	@FindBy(name="password")
	WebElement password;

	@FindBy(xpath="//button[@type='submit']")
	WebElement loginBtn;

	public void clickLoginButton() {
		loginButton.click();
	}

	public void enterEmail() {
		wait.until(ExpectedConditions.visibilityOf(email))
		    .sendKeys(config.getEmail());
	}

	public void enterPassword() {
		wait.until(ExpectedConditions.visibilityOf(password))
		    .sendKeys(config.getPassword());
	}

	public void clickLogin() {
		wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
	}

	public void login() {
		clickLoginButton();
		enterEmail();
		enterPassword();
		clickLogin();
	}
}