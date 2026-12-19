package com.cucumber.stepdef;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.testng.asserts.SoftAssert;

import com.manage.BaseConfig;
import com.manage.DriverManager;
import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef {
	WebDriver driver;
	@Given("Open the browser")
	public void open_the_browser() {
		
		driver = DriverManager.getBrowser("Edge");
		driver.manage().window().maximize();
	}

	@Given("Go to application")
	public void go_to_application() {
	    
		driver.get(BaseConfig.getConfig("URL")); 
	}

	@When("user able to go login page")
	public void user_able_to_go_login_page() {
	    
	    
	}

	@When("put user {string}")
	public void put_user(String User) {
	    System.out.println("User value from feature = " + User);
		new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getConfig(User));
	}

	@When("put password {string}")
	public void put_password(String Password) {
		System.out.println("Passowrd value from feature = " + Password);
		new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getConfig(Password));
	}

	@When("click login button")
	public void click_login_button() {
	    
		new SeleniumPageObjectModel(driver).getLogin().click();
	}

	@Then("user able to validate login success or fail based on {string} and {string}")
	public void user_able_to_validate_login_success_or_fail(String User, String Password) {
		SoftAssert sa = new SoftAssert();
		if (User.contains("Valid") && Password.contains("Valid")) {
			
			boolean logOutButtonIsDisplayed = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();

			sa.assertEquals(logOutButtonIsDisplayed, true);
			
		}
		else { //invalid or null = alert box = username or password wrong + logout not displayed
			
			Alert obj = driver.switchTo().alert();
			String alertText = obj.getText();
			obj.accept(); //clicks ok button
			sa.assertEquals(alertText, "Invalid username or password");
		}
		sa.assertAll();
	}
	@Then ("close all browsers")
	public void close_all_browsers() {
		driver.quit();
	}
			
}
