package com.application.modules;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

import com.selenium.pageobjectmodel.SeleniumPageObjectModel;

public class Account extends Login { //extends =  makes relation -> Inheritance
	WebDriver driver;
	SeleniumPageObjectModel pom;
	
	public void getAccount() {
		//Basic
		//Login login = new Login();
		//login.getLogin();
		//Basic 2
		//new Login().getLogin();
		
		//Mid-level <== inheritance
		//Account ac = new Account(); //child = both (good) = child takes money from parent and buys
		//ac.getLogin();
		
		//Account ac1 = new Login(); //1st child = not (child and parent go to mall = who pays)
		//ac1.getLogin();
		
		//Account ac11 = new Account(); //2nd child = not (child and parent go to mall = who pays)
		//ac11.getLogin();
		Login ac11 = new Account();
		driver = ac11.getLogin();
		
		pom = new SeleniumPageObjectModel(driver); 
		pom.getAccountButton().click();
	}
	public void accountTable() {
		List<WebElement> rows = pom.getRows(); //row 2
				
		System.out.println("Row count = " + rows.size());
		
		for (int i = 0; i < rows.size(); i++) { // 2 rows
		
			List<WebElement> column = driver.findElements(By.xpath("//table/tbody/tr[" + (i + 1) + "]/td"));
			for (int j = 0; j < column.size(); j++) { // 3 columns >> index j = 0 > 1 > 2
				String columnValue = column.get(j).getText();
				if (j == 0 && i == 0) { //account number = 2
					System.out.println("Account Number: " + columnValue);
				}
				if (j == 1 && i == 0) { //account type = 2
					System.out.println("Account Type: " + columnValue);
				}
				if (j == 2 && i == 0) { //account balance = 2
					System.out.println("Balance: " + columnValue);
				}
			}
		}
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(false, false);
	}
}
