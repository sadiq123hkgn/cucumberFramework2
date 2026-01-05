@Regression
Feature: To signup for new user account

  Scenario Outline: signup for new user account
    Given launch the application
    And user is navigating to signup page
    When enter first name as "<FirstName>" and last name as "<LastName>"
    And enter address as "<Address>", city as "<City>", state as "<State>" and zip code as "<ZipCode>"
    And enter phone number as "<PhoneNumber>"
    And enter SSN as "<SSN>"
    And enter username as "<UserName>",Password as "<Password>" and confirm password as "<ConfirmPassword>"
    And clik on register button
    Then validate succesful registration message
    And logout the application
    And close the application

    Examples: 
      | FirstName | LastName | Address | City        | State          | ZipCode | PhoneNumber | SSN      | UserName | Password | ConfirmPassword |
      | Sadiq     | R        | ABC     | Madanapalli | Andhra pradesh |  517325 |  9999999999 | 12345678 | sadiq1234 | sadiq123 | sadiq123      |
      | Anand     | R        | ABC     | Madanapalli | Andhra pradesh |  517325 |  9999999998 |   123456 | anand1234 | anand123 | anand123       |
