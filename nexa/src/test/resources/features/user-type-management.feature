Feature: User Type Management
  As a logged-in QA Superadmin
  I want to verify the User Type Management section
  So that I can confirm user types are accessible and manageable

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard
    When the user navigates to the "User Type Management" section

  @smoke @regression
  Scenario: User Type Management page loads successfully
    Then the "User Type Management" page should be displayed

  @regression
  Scenario: User Type Management page displays the user type list table
    Then a data table should be displayed

  @regression
  Scenario: User Type Management page has an Add button
    Then the "Add" button should be present

  @regression
  Scenario: User Type Management page has a search field
    Then a search input should be displayed
