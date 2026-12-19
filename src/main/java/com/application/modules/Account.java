package com.application.modules;

import java.util.List;

import org.apache.poi.ddf.EscherColorRef.SysIndexSource;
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
	public void getAccountDetailsStatements() {
		List<WebElement> detailStatement = driver.findElements(By.xpath("//*[@id='Details_Statements']/li"));
		
		System.out.println("rows/line count = " + detailStatement.size());
		
		int totalincome = 0;
		int totalexpenses = 0;
		for (int i = 0; i < detailStatement.size(); i++) {
			//System.out.println("Each row/line = " + detailStatement.get(i).getText());
			//System.out.println("Value = " + detailStatement.get(i).getText().split("=")[1]);
			String eachlineText = detailStatement.get(i).getText();
			String onlyValue = eachlineText.split("=")[1];
			
			if (onlyValue.contains("-")) {
				System.out.println("Expenses = " + onlyValue.replaceAll("\\W", ""));
				totalexpenses = totalexpenses + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
			}
			else {
				System.out.println("Income = " + onlyValue.replaceAll("\\W", ""));
				totalincome = totalincome + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
			}
			/*
			if (detailStatement.get(i).getText().split("=")[1].contains("-")) {
				//System.out.println("Expenses = " + detailStatement.get(i).getText().split("=")[1]);
				//expenses = expenses + detailStatement.get(i).getText().split("=")[1].replace("$-", "");
				String eachExpenses = detailStatement.get(i).getText().split("=")[1].replace("$-", "");
				expenses = expenses + Integer.parseInt(eachExpenses); //String ==> int 
			}
			else {
				//System.out.println("Income = " + detailStatement.get(i).getText().split("=")[1]);
				//income = income + detailStatement.get(i).getText().split("=")[1].replace("$", "");
				String eachIncome = detailStatement.get(i).getText().split("=")[1].replace("$", "");
				income = income + Integer.parseInt(eachIncome);//String ==> int 
			}
			*/
		}
		System.out.println("Total Income = " + totalincome);
		System.out.println("Total Expenses = " + totalexpenses);
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(totalincome, 2000);
		sa.assertEquals(totalexpenses, 330);
		sa.assertAll();
		//driver.quit();
	}

	public void getAccountMonthlyStatements() {

		List<WebElement> monthlyStatement = driver.findElements(By.xpath("//*[@id='Monthly_Statements']/li"));

		System.out.println("Monthly Statement count = " + monthlyStatement.size());
		
		int total = 0;
		
		for(int i = 0; i < monthlyStatement.size(); i++) {
			
			String line = monthlyStatement.get(i).getText();
			String Value =line.split("=")[1]; 
			
			total = total + Integer.parseInt(Value.replaceAll("\\W", ""));
			
			System.out.println(line);
		}
		
		System.out.println("Total = " + total);
		
		SoftAssert validation = new SoftAssert();
		validation.assertEquals(total, 4500);
		validation.assertAll();
	}
}
