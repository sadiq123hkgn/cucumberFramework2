@Regression
Feature: To test the customer login for parabank

  Background: 
    Given launch the application

  Scenario: Login using invalid credentials
    When enter the username as "john1" and password as "demo1"
    And click on login button
    Then validate error message
    And close the application
