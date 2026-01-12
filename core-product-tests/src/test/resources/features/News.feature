Feature: News Page test cases

  @TC-2
  Scenario: Get videos count by days ago
    Given I open the warriors page
    Then the page title should contain "State"
    And Select "..." nav option and select "News & Features" sub item
    And Verify if news loaded
    And Get all video count greater than 3
