Feature: LoggedIn user view

  Scenario: Validate user is able to view after login
    Given User Navigates to the Login page
    When User successfully enters login details
    Then User should be able to view product category page