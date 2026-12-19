




#Account Table
@Postive @TC_no
Scenario Outline: As a user of SmartTech Online Banking, validate account table
Given Open browser
And Go to application
When Need login with valid credentials
And Go to Account page
Then Table display or not
And Validate test data matches with "<Account Number>", "<Account Type>", "<Balance>"
Examples:
	|Account Number|Account Type|Balance
	|1234567890|Sarower Ahmmed (Personal)|$10,000.00|
	|0987654321|SmartTech Bussiness Acount|$3500.00|
	
#Detail Statement
2023-06-01 - Salary Deposit = $2000
2023-05-25 - Grocery Shopping = $-150
2023-05-20 - Restaurant Dinner = $-80
2023-05-15 - Utility Bill Payment = $-100

#Monthly Statement
#Yearly Statement
