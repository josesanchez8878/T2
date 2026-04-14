Feature: User Registration

  Scenario: Successful registration with valid data
    Given the user navigates to the register page
    When the user fills the form with first name "Jose", last name "Sanchez", email "i202335756@cibertec.pe", phone "987654321" and password "12345"
    And accepts the privacy policy
    And clicks on continue
    Then the user should see the registration message "Your Account Has Been Created!"