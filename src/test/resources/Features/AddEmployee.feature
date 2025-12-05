Feature: Add employees in the system

  Background:
    When user enters valid username and password
    And user clicks on login button
    Then user is able to login successfully
    When user clicks on PIM option
    And user clicks on Add Employee button


  Scenario: Adding an employee without ID
    When user enters firstname and middlename and lastname
    And user clicks on save button
    Then employee is added successfully


  Scenario: Adding an employee with ID
    When user enters firstname and middlename and lastname and employee ID
    And user clicks on save button
    Then employee is added successfully


  Scenario: Invalid Employee Information
    When user enters invalid employee information
    And user clicks on save button
    Then user is able to see error


