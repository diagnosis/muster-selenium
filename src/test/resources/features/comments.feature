Feature: Comments

  Scenario: Host posts a comment
    Given a verified hiker is logged in
    And the hiker has created an outing
    When I open the "Outing details" page for that outing
    And I type "Bring microspikes, the trail is icy" into "Comment box"
    And I click "Post comment"
    Then "Comments" should include "Bring microspikes, the trail is icy"