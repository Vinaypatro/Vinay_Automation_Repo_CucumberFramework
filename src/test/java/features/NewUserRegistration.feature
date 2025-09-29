Feature: New user registration view

  Scenario: Validate new user is able to view after clicking on new registration
    Given User Navigates to the Login page
    When User clicks on New registartion button
    Then User should be able to view the registartion page
