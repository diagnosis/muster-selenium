Feature: Login

  Scenario: Wrong password shows an error
    Given I open the "Login" page
    When I type "safa@test.com" into "Email"
    And I type "password2345S" into "Password"
    And I click "Log In"
    Then "Error" should show "invalid login credentials"

  Scenario: Hiker logs in with correct credentials
    Given a verified hiker exists
    And I open the "Login" page
    When I type the hiker's email into "Email"
    And I type the hiker's password into "Password"
    And I click "Log In"
    And I look at the "Header"
    Then "Profile name" should show the hiker's name