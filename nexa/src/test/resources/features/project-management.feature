Feature: Project Management
  As a logged-in QA Superadmin
  I want to verify the Project Management section
  So that I can confirm projects are accessible and manageable

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard
    When the user navigates to the "Project Management" section

  @smoke @regression
  Scenario: Project Management page loads successfully
    Then the "Project Management" page should be displayed

  @regression
  Scenario: Project Management page displays the project list table
    Then a data table should be displayed

  @regression
  Scenario: Project Management page has an Add button
    Then the "Add" button should be present

  @regression
  Scenario: Project Management page has a search field
    Then a search input should be displayed
