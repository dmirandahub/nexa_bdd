Feature: User Login
  As a registered user of Nexa
  I want to log in with my credentials
  So that I can access the application dashboard

  Background:
    Given the user is on the Nexa login page

  @smoke
  Scenario: Successful login with valid credentials
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard
    And the login page should no longer be displayed

  Scenario: Login Page is displayed correctly
    Then the log in page is displayed correctly

  Scenario: The user opens the Quick Reports Dashboard
    When the user enters username "dcustodio" and password "p@ssworD1"
    And the user clicks the Login button
    And the user selects client and project
    Then the user opens Quick Reports Dashboard


  @regression @smoke
  Scenario Outline: Login fails with various invalid credential combinations
    When the user enters username "<username>" and password "<password>"
    And the user clicks the Login button
    Then an error message should be displayed

    Examples:
      | username   | password     |
      | wrong_user | P@ssw0rd!    |
      | 22-6477    | wrongpass    |
      | '; DROP--  | hack         |



