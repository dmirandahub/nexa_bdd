Feature: Create User Page
As a logged-in QA Superadmin
I want to verify the Add User section
So that I can confirm the adding of user functionality

  Background:
    Given the user is on the Nexa login page
    When the user enters username "qsuperadmin" and password "Qsuperadmin@77"
    And the user clicks the Login button
    Then the user should be redirected to the dashboard
    When the user navigates to the "User Management" section

  Scenario: Add User Form is displayed
    And the user clicks add user button
    Then the add user form is displayed

  Scenario: Form Steps is displayed
    And the user clicks add user button
    Then the add user steps is displayed

  Scenario: Enter User Details
    When the user enters new user details
    And the user select all projects
    And the user clicks next button
    Then the overview of new user is displayed

  Scenario: Save User Details
    When the user enters new user details
    And the user select all projects
    And the user clicks next button
    And the user clicks the save button
    Then the new user information is displayed

#  Scenario: Save New User
#    And the user clicks add user button
#    And the user enters firstName "Divine" and middleName "Juanillo" and lastName "Perez" and suffix "" and emailAddress "djuanillo@bmailxxxx.com" and contactNo "9686045978"
#    And the user choose category "Admin Client (Full Regression)" and type "Administrator"
#    And the user clicks next button
#    Then the select project page is displayed
#  Scenario Outline: Enter User Details Multiple
#    And the user clicks add user button
#    And the user enters firstName "<firstName>" and middleName "<middleName>" and lastName "<lastName>" and suffix "<suffix>" and emailAddress "<emailAddress>" and contactNo "<contactNo>"
#    And the user choose category "<category>" and type "<type>"
#    And the user clicks next button
#    Then the select project page is displayed
#
#    Examples:
#      | firstName | middleName | lastName | suffix | emailAddress   | contactNo  | category                       | type |
#      | Diana     | Marie      | Miranda  |        | diana@test.com | 0912345678 | Admin Client (Full Regression) | QA   |
#      | Jay       | Cruz       | Benito   | Jr     | jay@test.com   | 0998765432 | Admin (Full Regression)        | QA   |
#      | Angelo    | Muil       | Who      | III    | angel@test.com | 0911223344 | Admin (Full Regression)        | QA   |

#    Then the Management page should be displayed correctly
#    When the Add User is clicked
#    Then Register New User page is displayed correctly
#    When Full Name is entered " " in Full Name text field
#    And Last Name is entered " " in Last Name text field
#    And Email Address is entered " " in Email Address text field
#    And Contact Number is entered " " in Contact Number text field
#    And User Category is entered " " in User Category field
#    And User Type is entered " " in User Type text field
#    And Next button is clicked
#    Then User Type project is displayed correctly
#    And selects at least one project for user access
#    And clicks "Next" to Review User Registration section
#    And Save button is clicked
#    Then the user should be created
#    And a successful prompt should be displayed