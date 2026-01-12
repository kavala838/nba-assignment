Feature: Get all footer links
  @TC-4
  Scenario: Get all footer links in bulls home page
    Given I open the bulls page
    Then the page title should contain "Chicago Bulls"
    And List all footer links
