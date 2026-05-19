Feature: Access Management
  As a logged-in QA Superadmin
  I want to verify the Access Management section
  So that I can confirm role permissions are accessible and manageable

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard
    When the user navigates to the "Access Management" section

  @smoke @regression
  Scenario: Access Management page loads successfully
    Then the "Access Management" page should be displayed

  @regression
  Scenario: Access Management page displays the permissions table
    Then a data table should be displayed

  @regression
  Scenario: Access Management page has an Add button
    Then the "Add" button should be present

  @regression
  Scenario: Access Management page has a search field
    Then a search input should be displayed
