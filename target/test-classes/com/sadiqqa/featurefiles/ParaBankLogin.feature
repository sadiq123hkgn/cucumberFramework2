@Smoke
Feature: To test the customer login for parabank

  Background: 
    Given launch the application

  @Sanity
  Scenario: Login using valid credentials
    When enter the username and password
    And click on login button
    Then display account overview page
    And logout the application
    And close the application

  @Regression
  Scenario: Open new account for valid user
    When enter the username and password
    And click on login button
    Then display account overview page
    And click on open account option
    And click on open new account button
    Then new account is created
    And logout the application
    And close the application
