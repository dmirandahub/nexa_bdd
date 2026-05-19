Feature: End-to-End User Flows
  As a logged-in QA Superadmin
  I want to verify complete user workflows from login through to each management section
  So that I can confirm the full application flow is functional

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard

  @e2e @smoke
  Scenario: Full login and dashboard verification flow
    Then the Admin Dashboard heading should be displayed
    And the Total Users widget should be displayed
    And the Total Clients widget should be displayed
    And the Total Projects widget should be displayed
    And the Activity Stream section should be displayed

  @e2e @regression
  Scenario Outline: Admin navigates to each management section from the dashboard
    When the user navigates to the "<section>" section
    Then the "<section>" page should be displayed

    Examples:
      | section              |
      | User Management      |
      | User Type Management |
      | Client Management    |
      | Project Management   |
      | Access Management    |
      | User Type Category   |
      | Test Management      |
      | Issues Management    |
      | Calendar Management  |
