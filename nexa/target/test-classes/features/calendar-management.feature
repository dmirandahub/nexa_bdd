Feature: Calendar Management
  As a logged-in QA Superadmin
  I want to verify the Calendar Management section
  So that I can confirm schedules and events are accessible and manageable

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard
    When the user navigates to the "Calendar Management" section

  @smoke @regression
  Scenario: Calendar Management page loads successfully
    Then the "Calendar Management" page should be displayed

  @regression
  Scenario: Calendar Management page displays event entries
    Then a data table should be displayed

  @regression
  Scenario: Calendar Management page has an Add button
    Then the "Add" button should be present
