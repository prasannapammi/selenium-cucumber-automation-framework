Feature: Login functionality

  Scenario: Valid login
    Given user is on login page
    When user enters username and password
    Then user should see homepage

  Scenario: Invalid login
    Given user is on login page
    When user enters invalid username and password
    Then user should see error message
  Scenario: Login with empty credentials
    Given user is on login page
    When user clicks login without entering credentials
    Then user should see error message for empty fields
  Scenario: Login with locked user
    Given user is on login page
    When user enters locked username and password
    Then user should see locked user error message