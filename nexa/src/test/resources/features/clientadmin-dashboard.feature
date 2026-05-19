Feature: Client Admin Dashboard
  As a logged QA Client Admin
  I want to verify the Quick Reports Dashboard Page
  So that I can confirm Dashboard functionalities and elements

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    And the user selects client and project
    Then the user opens Quick Reports Dashboard

  Scenario: The menu toolbar and profile is visible
    Then the menu toolbar and dropdown is complete and visible