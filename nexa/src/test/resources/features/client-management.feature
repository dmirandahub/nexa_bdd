Feature: Client Management
  As a logged-in QA Superadmin
  I want to verify the Client Management section
  So that I can confirm client records are accessible and manageable

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard
    When the user navigates to the "Client Management" section

  @smoke @regression
  Scenario: Client Management page loads successfully
    Then the "Client Management" page should be displayed

  @regression
  Scenario: Client Management page displays the client list table
    Then a data table should be displayed

  @regression
  Scenario: Client Management page has an Add button
    Then the "Add" button should be present

  @regression
  Scenario: Client Management page has a search field
    Then a search input should be displayed
