package com.application.modules;

//import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import com.manage.BaseConfig;
import com.manage.DriverManager;
import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

public class Login { //properties = getLogin()
	
	//basic selenium code
	public WebDriver getLogin() {
		WebDriver driver = DriverManager.getBrowser("Edge"); //1
		driver.manage().window().maximize();
	
		driver.get(BaseConfig.getConfig("URL")); //2
		
		//SeleniumPageObjectModel pom = new SeleniumPageObjectModel();
		
		//3
		new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getConfig("USER_NAME"));
		new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getConfig("PASSWORD"));
		new SeleniumPageObjectModel(driver).getLogin().click();
		//4
		boolean logOutButtonIsDisplayed = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(logOutButtonIsDisplayed, logOutButtonIsDisplayed);
		sa.assertAll();
		//driver.quit();
		return driver; 
	}
}
/*public class Login {
	
	//basic Selenium code
	public void getLogin() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Nisa/Desktop/qa_online%20Banking%20monthly_yearly%20statement.html");
		
		driver.findElement(By.xpath("//*[@id='username']")).sendKeys("Batch45");
		driver.findElement(By.xpath("//*[@id='password']")).sendKeys("Student123@");
		driver.findElement(By.xpath("//*[@type='submit']")).click();
		
		boolean logOutButtonIsDisplayed = driver.findElement(By.xpath("//*[@id='logoutButton']")).isDisplayed();
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(logOutButtonIsDisplayed, logOutButtonIsDisplayed);
		sa.assertAll();
		driver.quit();	
	}
}
*/