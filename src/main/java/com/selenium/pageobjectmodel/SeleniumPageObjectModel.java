package com.selenium.pageobjectmodel;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SeleniumPageObjectModel {
	//Java constructor = to remove driver null
	//constructor name = same as Class
	//same structure like method ==> never use void or static word
	WebDriver driver;
	public SeleniumPageObjectModel(WebDriver driver){
		//selenium code
		PageFactory.initElements(driver, this);
	}
	
	//Java encapsulation: 
		//variable private = cannot go outside of the class
		//method public getter() & setter() or both
	//FindBy = Selenium annotation
	
	@FindBy(xpath = "//*[@id='username']")
	private WebElement user; //1
	
	@FindBy(xpath = "//*[@id='password']")
	private WebElement password;
	
	@FindBy(xpath = "//*[@type='submit']")
	private WebElement login;
	
	@FindBy(xpath = "//*[@id='logoutButton']")
	private WebElement logOut;

	//account button
	@FindBy(xpath = "//*[@id='accountButton']")
	private WebElement accountButton;
	
	//account table
	@FindBy(xpath = "//table/tbody/tr")
	private List<WebElement> rows; //multiple
	
	public WebElement getUser() {
		return user;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLogin() {
		return login;
	}

	public WebElement getLogOut() {
		return logOut;
	}

	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getAccountButton() {
		return accountButton;
	}

	public List<WebElement> getRows() {
		return rows;
	}
	
}
