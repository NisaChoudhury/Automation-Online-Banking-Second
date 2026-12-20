package com.cucumber.stepdef;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
	/*////////////////////////////////////////////////////////////////////////////////////////////////////////////////*/
	@Given("Open browser")
	public void open_browser() {
		driver = DriverManager.getBrowser("Edge");
		driver.manage().window().maximize();
	}

	@When("Need login with valid credentials")
	public void need_login_with_valid_credentials(String User, String Password) {
		
		new SeleniumPageObjectModel(driver).getUser().sendKeys(BaseConfig.getConfig(User));
		new SeleniumPageObjectModel(driver).getPassword().sendKeys(BaseConfig.getConfig(Password));
		new SeleniumPageObjectModel(driver).getLogin().click();
          
		boolean status = new SeleniumPageObjectModel(driver).getLogOut().isDisplayed();
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(status, true);
		sa.assertAll();
	}

	@When("Go to Account page")
	public void go_to_account_page() {
		
		new SeleniumPageObjectModel(driver).getAccountButton().click();
	    
	}

	@Then("Table display or not")
	public void table_display_or_not() {
		List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));
   	 
   	 SoftAssert sa = new SoftAssert();

        for (int i = 0; i < rows.size(); i++) {
        	List<WebElement> columns = rows.get(i).findElements(By.xpath("./td"));
        	sa.assertEquals(columns.size(), 3);
        }
        
        sa.assertEquals(rows.size(), 2);
        sa.assertAll();
	}

	@Then("Validate test data matches with {string}, {string}, {string}")
	public void validate_test_data_matches_with(String accountNumber, String accountType, String balance) {
		SoftAssert sa = new SoftAssert();

        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

        for (int i = 0; i < rows.size(); i++) {

            List<WebElement> columns = rows.get(i).findElements(By.xpath("./td"));

            if (columns.get(0).getText().trim().equals(accountNumber)) {

                sa.assertEquals(columns.get(1).getText().trim(), accountType);
                sa.assertEquals(columns.get(2).getText().trim(), balance);

            }
        }

        System.out.println("Account table positive test case pass");

        sa.assertAll();
	}

	@Then("Validate test data not match with {string}, {string}, {string}")
	public void validate_test_data_not_match_with(String accountNumber, String accountType, String balance) {
		SoftAssert sa = new SoftAssert();

        List<WebElement> rows = driver.findElements(By.xpath("//table/tbody/tr"));

        for (int i = 0; i < rows.size(); i++) {
        	
            List<WebElement> columns = rows.get(i).findElements(By.xpath("./td"));
            
            sa.assertNotEquals(columns.get(0).getText().trim(), accountNumber);
            sa.assertNotEquals(columns.get(1).getText().trim(), accountType);
            sa.assertNotEquals(columns.get(2).getText().trim(), balance);
        }
        sa.assertAll();
	}

	@Then("Detail Statement display or not")
	public void detail_statement_display_or_not() {
		List<WebElement> detailStatment	=driver.findElements(By.xpath("//*[@id='Details_Statements']/li"));
	    
    	int income = 0;
    	int expenses = 0;
    	
    	for(int i = 0; i < detailStatment.size(); i++) {
    		String eachlineText =detailStatment.get(i).getText();
    		String onlyValue =eachlineText.split("=")[1];
    		
    		if(onlyValue.contains("-")) {
    			expenses = expenses + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
    		}
    		else {
    			income = income + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
    		}	
    	}
    	SoftAssert sa = new SoftAssert();
    	sa.assertEquals(detailStatment.size(), 4);
    	sa.assertEquals(income, 2000);
    	sa.assertEquals(expenses, 330);
    	sa.assertAll();
	}

	 @Then("Validate data match with {string},{string}")
	    public void validate_data_match_with(String income, String expenses) {
	        
	    	List<WebElement> detailStatment	= driver.findElements(By.xpath("//*[@id='Details_Statements']/li"));
	        
	    	int totalincome = 0;
	    	int totalexpenses = 0;
	    	
	    	for(int i = 0; i < detailStatment.size(); i++) {
	    		String eachlineText =detailStatment.get(i).getText();
	    		String onlyValue =eachlineText.split("=")[1];
	    		if(onlyValue.contains("-")) {
	    			totalexpenses =totalexpenses + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
	    		}
	    		else {
	    			totalincome =totalincome + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
	    		}
	    	}
	    	SoftAssert sa = new SoftAssert();
	    	sa.assertEquals(totalincome, Integer.parseInt(income));
	    	sa.assertEquals(totalexpenses, Integer.parseInt(expenses));
	    	
	    	System.out.println("Total Income = " + totalincome + " Positive test case income = " + Integer.parseInt(income));
	    	System.out.println("Total Expenses = " + totalexpenses + " Positive test case expenses = " + Integer.parseInt(expenses));
	    	System.out.println("Test Pass:");
	    	
	    	sa.assertAll();
	    }

	    @Then("Validate data not match with {string},{string}")
	    public void validate_data_not_match_with(String income, String expenses) {
	    	List<WebElement> detailStatment	= driver.findElements(By.xpath("//*[@id='Details_Statements']/li"));
	        
	    	int totalincome = 0;
	    	int totalexpenses = 0;
	    	
	    	for(int i = 0; i < detailStatment.size();i++) {
	    		String eachlineText = detailStatment.get(i).getText();
	    		String onlyValue = eachlineText.split("=")[1];
	    		if(onlyValue.contains("-")) {
	    			totalexpenses = totalexpenses + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
	    		}
	    		else {
	    			totalincome = totalincome + Integer.parseInt(onlyValue.replaceAll("\\W", ""));
	    		}
	    		
	    	}
	    	SoftAssert sa = new SoftAssert();
	    	sa.assertEquals(detailStatment.size(), 4);
	    	sa.assertNotEquals(totalincome, Integer.parseInt(income));
	    	sa.assertNotEquals(totalexpenses, Integer.parseInt(expenses));
	    	
	    	System.out.println("Total Income = " + totalincome + " Negative test case income = " + Integer.parseInt(income));
	    	System.out.println("Total Expenses = " + totalexpenses + " Negative test case expenses = " + Integer.parseInt(expenses));
	    	System.out.println("Test Pass:");
	    	sa.assertAll();    
	    }

	    @Then("Monthly statement display or not")
	    public void monthly_statement_display_or_not() {
	        
	    	List<WebElement> monthlyStatment = driver.findElements(By.xpath("//*[@id='Monthly_Statements']/li"));
			
			int totalBalance = 0;
			
			for(int i = 0; i < monthlyStatment.size(); i++) {
				
				String line = monthlyStatment.get(i).getText();
				String Value =line.split("=")[1]; 
				totalBalance = totalBalance + Integer.parseInt(Value.replaceAll("\\W", ""));
			}
			SoftAssert validation = new SoftAssert();
			validation.assertEquals(monthlyStatment.size(), 3);
			validation.assertEquals(totalBalance, 4500);
			validation.assertAll();
	    }

	    @Then("Validate data match with {string}, {string}, {string}")
	    public void validate_data_match_with(String month, String year, String value) {
	       
			List<WebElement> monthlyStatment = driver.findElements(By.xpath("//*[@id='Monthly_Statements']/li"));

		    SoftAssert validation = new SoftAssert();

		    for(int i = 0; i < monthlyStatment.size(); i++) {

		        String line = monthlyStatment.get(i).getText();

		        String actualMonth = line.split(" ")[0];
		        String actualYear = line.split(" ")[1];
		        String actualValue = line.split("=")[1].replaceAll("\\W", "").trim();

		        if(actualMonth.equals(month)) {

		            validation.assertEquals(actualYear, year);
		            validation.assertEquals(actualValue, value);
		            
		            System.out.println("Expected Month: " + month + " | Actual Month: " + actualMonth);
		            System.out.println("Expected Year: " + year + " | Actual Year: " + actualYear);
		            System.out.println("Expected Balance: " + value + " | Actual Balance: " + actualValue);
		        }
		    }
		   System.out.println("Monthly Statement Positive Test cases passed");
		   validation.assertAll();
	    }

	    @Then("Validate test data does not match with {string}, {string}, {string}")
	    public void validate_test_data_does_not_match_with(String month, String year, String value) {
	        
	    	List<WebElement> monthlyStatment = driver.findElements(By.xpath("//*[@id='Monthly_Statements']/li"));

		    SoftAssert validation = new SoftAssert();

		    for(int i = 0; i < monthlyStatment.size(); i++) {

		        String line = monthlyStatment.get(i).getText();

		        String actualMonth = line.split(" ")[0];
		        String actualYear = line.split(" ")[1];
		        String actualValue = line.split("=")[1].replaceAll("\\W", "").trim();

		        if(actualMonth.equals(month)) {
		            validation.assertNotEquals(actualYear, year);
		            validation.assertNotEquals(actualValue, value);
		        }
		        System.out.println("Expected Month: " + month + " | Actual Month: " + actualMonth);
	            System.out.println("Expected Year: " + year + " | Actual Year: " + actualYear);
	            System.out.println("Expected Balance: " + value + " | Actual Balance: " + actualValue);
		    }
		   System.out.println("Monthly Statement Negative Test cases passed");
		   validation.assertAll();   
	    }

	    @Then("Yearly statement display or not")
	    public void yearly_statement_display_or_not() {
	        
	    	List<WebElement> yearlyStatement =driver.findElements(By.xpath("//*[@id='Yearly_Statements']/li"));
			int totalBalance = 0;
			
			for(int i = 0; i < yearlyStatement.size(); i++ ) {
				String line = yearlyStatement.get(i).getText();
				String balance = line.split("=")[1]; 
				
				totalBalance = totalBalance + Integer.parseInt(balance.replaceAll("\\W", "")); 
			}
			SoftAssert validation = new SoftAssert();
			validation.assertEquals(yearlyStatement.size(), 3);
			validation.assertEquals(totalBalance, 3500);
			validation.assertAll();  
	    }

	    @Then("Validate test data match with {string}, {string}")
	    public void validate_test_data_match_with(String year, String amount) {
	    	  List<WebElement> yearlyStatement = driver.findElements(By.xpath("//*[@id='Yearly_Statements']/li"));
	    	    SoftAssert validation = new SoftAssert();

	    	    for (int i = 0; i < yearlyStatement.size(); i++) {
	    	        String line = yearlyStatement.get(i).getText();
	    	        String actualYear = line.split("-")[0].trim();
	    	        String actualBalance = line.split("=")[1].replaceAll("\\W", "").trim();

	    	        if (actualYear.equals(year.trim())) {
	    	            validation.assertEquals(actualBalance, amount.trim());

	    	            System.out.println("Expected Year: " + year + " | Actual Year: " + actualYear);
	    	            System.out.println("Expected Balance: " + amount + " | Actual Balance: " + actualBalance);
	    	        }
	    	    }
	    	    validation.assertAll();
	    }

	    @Then("Validate test data does not match with {string}, {string}")
	    public void validate_test_data_does_not_match_with(String year, String amount) {
	    	
	    	List<WebElement> yearlyStatement =driver.findElements(By.xpath("//*[@id='Yearly_Statements']/li"));
	    	
	    	SoftAssert validation = new SoftAssert();
	    	
	    	for(int i = 0; i <yearlyStatement.size();i++) {
	    		String line = yearlyStatement.get(i).getText();
	    		
	    		String actualYear = line.split("-")[0];
	    		String actualBalance = line.split("=")[1].replaceAll("\\W", "");
	    		
	    		if(actualYear.equals(year)) {
	    			validation.assertNotEquals(actualBalance, amount);
	    		}
	    		System.out.println("Expected Year: " + year + " | Actual Year: " + actualYear);
	    		System.out.println("Expected Balance: " + amount + " | Actual Balance: " + actualBalance);	
	    	}
	    	System.out.println("Yearly Statement Negative Test case Passed");
	    	validation.assertAll(); 
	    }		
}
