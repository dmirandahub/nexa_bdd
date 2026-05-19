Feature: Admin Dashboard
  As a logged-in QA Superadmin
  I want to verify the Admin Dashboard page
  So that I can confirm key dashboard elements are functional

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard

  @smoke @regression
  Scenario: Dashboard heading is displayed after login
    Then the Admin Dashboard heading should be displayed

  @regression @smoke
  Scenario: Dashboard displays all summary statistic widgets
    Then the Total Users widget should be displayed
    And the Total Clients widget should be displayed
    And the Total Projects widget should be displayed

  @regression @smoke
  Scenario Outline: Navigation menu items are visible in the sidebar
    Then the "<menuItem>" navigation menu item should be visible

    Examples:
      | menuItem             |
      | User Management      |
      | User Type Management |
      | Client Management    |
      | Project Management   |
      | Access Management    |
      | User Type Category   |
      | Test Management      |
      | Issues Management    |
      | Calendar Management  |

  @regression @smoke
  Scenario: Activity Stream section is displayed on the dashboard
    Then the Activity Stream section should be displayed
