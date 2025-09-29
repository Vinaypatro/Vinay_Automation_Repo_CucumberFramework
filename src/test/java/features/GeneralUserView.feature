Feature: General view

  Scenario: Validate general user is able to view products without logging in
    Given User Navigates to the Online products page
    When User clicks on Formal shoes dropdown
    Then User should be able to view the Products