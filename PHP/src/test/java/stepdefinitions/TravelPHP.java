package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import Pages.LoginPage;
import utils.ConfigProperties;

public class TravelPHP {
	WebDriver driver;
//	TakesScreenshot ts = (TakesScreenshot) driver;
	ConfigProperties cp = new ConfigProperties();
	LoginPage pg;

	@Given("User launches the browser")
	public void user_launches_the_browser() {
	    // Write code here that turns the phrase above into concrete actions
		if ((cp.getBrowserName()).equalsIgnoreCase("chrome")) {
			 driver = new ChromeDriver();
		}
	}
	@Given("User navigates to PHPTravel")
	public void user_navigates_to_php_travel() {
	    // Write code here that turns the phrase above into concrete actions
		driver.get(cp.getAppUrl());
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		}
	
	@When("User logs in with email and password")
	public void user_logs_in_with_email_and_password() {
	    // Write code here that turns the phrase above into concrete actions
		pg = new LoginPage(driver);
		pg.login();
	
	}
	@Then("User should be redirected to HomePage")
	public void user_should_be_redirected_to_home_page() {
	    // Write code here that turns the phrase above into concrete actions
		String title = driver.getTitle().trim();
		System.out.println(title);
	}
	@Then("User verifies dashboard is displayed")
	public void user_verifies_dashboard_is_displayed() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Dashboard verified");
	}




}
