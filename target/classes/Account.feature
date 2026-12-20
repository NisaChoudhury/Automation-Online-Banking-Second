@Functional @Smoke @Regression
Feature: Account function test
Background:
Given Open browser
And Go to application
When Need login with valid credentials
And Go to Account page
And close all browsers

#Account Table
@Postive @TC_no
Scenario Outline: As a user of SmartTech Online Banking, validate account table

Then Table display or not
And Validate test data matches with "<Account Number>", "<Account Type>", "<Balance>"
Examples:
	|Account Number|Account Type              |Balance   |
	|1234567890    |Sarower Ahmmed (Personal) |10,000.00 |
	|0987654321    |SmartTech Bussiness Acount|3500.00   |
	
@Negative @TC_no
Scenario Outline: As a user of SmartTech Online Banking, validate account table

Then Table display or not
And Validate test data not match with "<Account Number>", "<Account Type>", "<Balance>"
Examples:
	|Account Number|Account Type         |Balance  |
	|12345890      |Adam (Personal)      |13,000.00|
	|09874321      |John Bussiness Acount|6000.00  |
	
#Detail Statement
@Postive @TC_no
Scenario Outline: As a user of SmartTech Online Banking, validate detail statements

Then Detail Statement display or not
And Validate data matches with "<Income>", "<Expenses>"
Examples:
	|Income|Expenses|
	|2000  |330     |

@Negative @TC_no
Scenario Outline: As a user of SmartTech Online Banking, validate detail statements

Then Detail Statement display or not
And Validate data not match with "<Income>", "<Expenses>"
Examples:
	|Income|Expenses|
	|4000  |930     |

#Monthly Statements
@Positive @TC_no
Scenario Outline: As a user of smartech Online banking, validate monthly statement

Then Monthly statement display or not
And Validate monthly statement "<Month>","<Year>","<Amount>"
Examples:
	|Month|Year|Amount|
	|June |2023|2000  |
	|May  |2023|1500  |
	|April|2023|1000  |

@Negative @TC_no
Scenario Outline: As a user of smartech Online banking, validate incorrect monthly statement

Then Monthly statement display or not
And Validate monthly statement not match "<Month>","<Year>","<Amount>"
Examples:
	|Month  |Year|Amount|
	|June   |2023|1000  |
	|March  |2023|1400  |
	|January|2023|1100  |

#Yearly Statements
@Positive @TC_no
Scenario Outline: As a user of smartech Online banking, validate yearly statement

Then Yearly statement display or not
And Validate yearly statement "<Year>","<Balance>"
Examples:
    |Year|Amount|
    |2023|2000  |
    |2022|1000  |
    |2021|500   |

@Negative @TC_no
Scenario Outline: As a user of smartech Online banking, validate incorrect yearly statement

Then Yearly statement display or not
And Validate yearly statement not match "<Year>","<Balance>"
Examples:
	|Year|Amount|
    |2024|3000  |
    |2023|2000  |
    |2022|600   |