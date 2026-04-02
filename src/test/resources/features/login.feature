Feature: Login functionality

  Scenario: Valid login
    Given user is on login page
    When user enters username and password
    Then user should see homepage

  Scenario: Invalid login
    Given user is on login page
    When user enters invalid username and password
    Then user should see error message