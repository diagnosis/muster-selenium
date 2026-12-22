Feature: Sessions

  Scenario: Two hikers are logged in at the same time
    Given a verified hiker "host" is logged in
    And a verified hiker "guest" is logged in
    When I switch to "host"
    And I look at the "Header"
    Then "Profile name" should show the hiker's name
    When I switch to "guest"
    Then "Profile name" should show the hiker's name