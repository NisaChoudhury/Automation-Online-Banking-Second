@Functional @Smoke @Regression 
Feature: Login function test
#Background:

@Positive @Negative @TC_NO_JIRA
Scenario Outline: As a user, need to test login function with credentials
 Given Open the browser
 And Go to application
 When user able to go login page
 And put user "<User>" 
 And put password "<Password>"
 And click login button
 Then user able to validate login success or fail based on "<User>" and "<Password>"
 And close all browsers
 
Examples:

|User|Password|
|USER_Valid|PASSWORD_Valid|
|USER_Invalid|PASSWORD_Valid|
|USER_Valid|PASSWORD_Invalid|
|USER_Invalid|PASSWORD_Invalid|
|USER_null|PASSWORD_Valid|
|USER_Valid|PASSWORD_null|
|USER_null|PASSWORD_null|