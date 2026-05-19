Feature: User Login
  As a registered user of Nexa
  I want to log in with my credentials
  So that I can access the application dashboard

  Background:
    Given the user is on the Nexa login page

    Scenario: Login Page is displayed correctly
      Then the log in page is displayed correctly

    Scenario: The user opens the Quick Reports Dashboard
      When the user enters username "dcustodio" and password "p@ssworD1"
      And the user clicks the Login button
      And the user selects client and project
      Then the user opens Quick Reports Dashboard

    Scenario: Forget Password Reset Link
      When the user clicks forget password link
      When the user fill out the forgot password form with username "dcustodio"
      Then the user should be redirected to the dashboard


    Scenario: Logout Button
      When the user enters username "dcustodio" and password "p@ssworD1"
      And the user clicks the Login button
      And the user selects client and project
      And the user navigate to account setting
      And the user clicks the logout button
      Then the log in page is displayed correctly

#    Scenario: Menu Button Displayed Correctly
#      When the user enters username "dcustodio" and password "p@ssworD1"
#      And the user clicks the Login button
#      And the user selects client and project
#      Then the menu buttons are displayed correctly


