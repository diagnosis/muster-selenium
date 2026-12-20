Feature: Login

  Scenario: Wrong password shows an error
    Given I open the "Login" page
    When I type "safa@test.com" into "Email"
    And I type "password2345S" into "Password"
    And I click "Log In"
    Then "Error" should show "invalid login credentials"