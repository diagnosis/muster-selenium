Feature: Outing details

  Scenario: Organizer sees the outing they created
    Given a verified hiker is logged in
    And the hiker has created an outing with:
      | max_size   | 6        |
      | host_seats | 4        |
      | difficulty | moderate |
      | pace       | relaxed  |
    When I open the "Outing details" page for that outing
    Then "Title" should show the outing's title

  Scenario: Outing page shows the destination
    Given a verified hiker is logged in
    And the hiker has created an outing with:
      | destination | Rattlesnake Ledge |
    When I open the "Outing details" page for that outing
    Then "Destination" should show "Rattlesnake Ledge"

  Scenario: Organizer is listed as a member
    Given a verified hiker is logged in
    And the hiker has created an outing
    When I open the "Outing details" page for that outing
    Then "Who's going" should include the hiker's name