Feature: Header

  Scenario: Logged-in hiker sees their name
    Given a verified hiker is logged in
    When I look at the "Header"
    Then "Profile name" should show the hiker's name