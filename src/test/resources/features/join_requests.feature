Feature: Join requests

  Scenario: Host accepts a rider's request
    Given a verified hiker "host" is logged in
    And the hiker has created an outing with:
      | max_size   | 6 |
      | host_seats | 4 |
    And a verified hiker "member" is logged in
    When I open the "Outing details" page for that outing
    And I click "Request to join"
    And I click "Rider"
    And I click "Send request"
    Then "Slot message" should show "Requested — waiting on host"
    When I switch to "host"
    And I open the "Outing details" page for that outing
    And I click "First request"
    And I click "Accept"
    Then "Who's going" should include the hiker "member"

  Scenario: Accepted member sees they are going
    Given a verified hiker "host" is logged in
    And the hiker has created an outing with:
      | max_size   | 6 |
      | host_seats | 4 |
    And a verified hiker "member" is logged in
    And "member" has requested to join as a rider
    And "host" has accepted the request of "member"
    When I open the "Outing details" page for that outing
    Then "Slot message" should show "You're going! 🎉"

  Scenario: Host declines a request
    Given a verified hiker "host" is logged in
    And the hiker has created an outing with:
      | max_size   | 6 |
      | host_seats | 4 |
    And a verified hiker "member" is logged in
    And "member" has requested to join as a rider
    When I switch to "host"
    And I open the "Outing details" page for that outing
    And I click "First request"
    And I click "Decline"
    And I switch to "member"
    And I open the "Outing details" page for that outing
    Then "Slot message" should show "The host declined this request."

  Scenario: Latecomer sees the outing is full
    Given a verified hiker "host" is logged in
    And the hiker has created an outing with:
      | max_size   | 2 |
      | host_seats | 2 |
    And a verified hiker "member" is logged in
    And "member" has requested to join as a rider
    And "host" has accepted the request of "member"
    And a verified hiker "latecomer" is logged in
    When I open the "Outing details" page for that outing
    Then "Full warning" should be visible