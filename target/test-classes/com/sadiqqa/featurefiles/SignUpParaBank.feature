@Sanity
Feature: To signup for new customer account

  Background: 
    Given launch the application

  Scenario: Signup for new account
    Given user is navigating to signup page
    When user entered signup details
      | Sadiq | R | ABC | Madanapalli | Andhra pradesh | 517325 | 9999999999 | 12345678 | sadiq12345 | sadiq123 | sadiq123 |
    Then click on register button
    And validate succesful registration message
    And logout the application
    And close the application
