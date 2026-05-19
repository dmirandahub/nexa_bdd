Feature: Test Management
  As a logged-in QA Superadmin
  I want to verify the Test Management section
  So that I can confirm test cases and suites are accessible and manageable

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard
    When the user navigates to the "Test Management" section

  @smoke @regression
  Scenario: Test Management page loads successfully
    Then the "Test Management" page should be displayed

  @regression
  Scenario: Test Management page displays the test list table
    Then a data table should be displayed

  @regression
  Scenario: Test Management page has an Add button
    Then the "Add" button should be present

  @regression
  Scenario: Test Management page has a search field
    Then a search input should be displayed
