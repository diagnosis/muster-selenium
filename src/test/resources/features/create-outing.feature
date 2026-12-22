Feature: Create outing

  Scenario: Logged-in hiker can open the form
    Given a verified hiker is logged in
    When I open the "Create outing" page
    Then "Heading" should show "Create outing"

  Scenario: Hiker creates an outing through the form
    Given a verified hiker is logged in
    When I open the "Create outing" page
    And I type "Sunrise at Rattlesnake Ledge" into "Title"
    And I type "Rattlesnake Ledge" into "Destination"
    And I type "North Bend park and ride" into "Meet label"
    And I type a time 3 days from now into "Starts at"
    And I click "Easy"
    And I click "Relaxed"
    And I click "Submit"
    And I look at the "Outing details"
    Then "Title" should show "Sunrise at Rattlesnake Ledge"
    And "Destination" should show "Rattlesnake Ledge"