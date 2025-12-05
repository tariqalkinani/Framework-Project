Feature: Login User Story

  @valid
  Scenario: Valid Admin Login
    When user enters valid username and password
    And user clicks on login button
    Then user is able to login successfully


  @invalid @Tariq
  Scenario: Empty Username
    When user does not enter a username
    And user clicks on login button
    Then user is able to see a username error

  @invalid @Sprint1
  Scenario: Empty Password
    When user does not enter a password
    And user clicks on login button
    Then user is able to see a password error

  @invalid @Sprint2
  Scenario: Invalid Credentials
    When user enters invalid username and password
    And user clicks on login button
    Then user is able to see error message
