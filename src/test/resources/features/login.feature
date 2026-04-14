Feature: User Login

  Scenario: Successful login with valid credentials
    Given the user navigates to the login page
    When the user enters email "i202335756@cibertec.pe" and password "12345"
    And clicks on the login button
    Then the user should see the name "Jose" in the page header

  Scenario: Failed login with wrong password
    Given the user navigates to the login page
    When the user enters email "i202335756345345@cibertec.pe" and password "123"
    And clicks on the login button
    Then the user should see the message "Warning: No match for E-Mail Address and/or Password."