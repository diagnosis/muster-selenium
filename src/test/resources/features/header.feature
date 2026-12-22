Feature: Header

  Scenario: Logged-in hiker sees their name
    Given a verified hiker is logged in
    When I look at the "Header"
    Then "Profile name" should show the hiker's name

  Scenario: Visitor sees the log in link
    Given I open the "Login" page
    When I look at the "Header"
    Then "Log in" should show "Log in"

  Scenario: Hiker logs out
    Given a verified hiker is logged in
    When I look at the "Header"
    And I click "Log out"
    Then "Log in" should show "Log in"