package com.nexa.stepsdefs;

import com.nexa.pages.LoginPage;
import com.nexa.pages.UserManagementPage2;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class AddUserSteps {
    public final LoginPage loginPage = new LoginPage();
    public final UserManagementPage2 manPage = new UserManagementPage2();
    @Given("the User login as a Client Admin")
    public void theUserLoginAsAClientAdmin(String username, String password){
        loginPage.open();
        loginPage.overRideSecurity();
        System.out.println("User is logging in using user and pass");
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        System.out.println("Click login button");
        loginPage.clickLoginButton();
        loginPage.selectClient();
        loginPage.selectProject();
        loginPage.clickLoginButton();
    }
    @When("the user open the User Management Page")
    public void theUserOpenTheUserManagementPage(){
        System.out.println("Opens the Management Page");
        manPage.openUserManPage();
    }
    @Then("the Add User button is displayed")
    public void theAddUserButtonIsDisplayed(){
        System.out.println("Add User Button is displayed");
        Assert.assertTrue(manPage.isAddUserButtonDisplayed());
    }
    @When("the user clicks add user button")
    public void theUserClicksAddUserButton(){
        System.out.println("Clicks Add User Button");
        manPage.clickAddUser();
    }
    @Then("the add user form is displayed")
    public void theUserFormIsDisplayed(){
        System.out.println("Add User Form is displayed");
        Assert.assertTrue(manPage.isAddUserFormDisplayed());
    }
    @Then("the add user steps is displayed")
    public void theUserStepsIsDisplayed(){
        System.out.println("Add User Steps is displayed");
        Assert.assertTrue(manPage.isAddUserStepsDisplayed());
    }
    @When("the user enters firstName {string} and middleName {string} and lastName {string} and suffix {string} and emailAddress {string} and contactNo {string}")
    public void addNewUserForm(String firstName, String middleName , String lastName, String suffix, String emailAdd, String contactNumber){
        manPage.enterFirstname(firstName);
        manPage.enterMiddlename(middleName);
        manPage.enterLastname(lastName);
        manPage.enterSuffix(suffix);
        manPage.enterEmailAddress(emailAdd);
        manPage.enterContact(contactNumber);
    }
    @When("the user enters new user details")
    public void addUserForm(){
        manPage.clickAddUser();
        manPage.enterFirstname("Diana");
        manPage.enterMiddlename("Mendoza");
        manPage.enterLastname("Rizal");
        manPage.enterSuffix("");
        manPage.enterEmailAddress("testemail@test.com");
        manPage.enterContact("9456789012");
        manPage.chooseCategory("Admin Client (Full Regression)");
        manPage.chooseType("ADMINISTRATOR");
        manPage.clickNextButton();
    }
    //    @When("the user choose category {string} and type {string}")
    //    public void userTypeDropdown(String category, String type){
    //        manPage.chooseCategory(category);
    //        manPage.chooseType(type);
    //    }
    @When("the user clicks next button")
    public void theUserClicksNextButton(){
        manPage.clickNextButton();
    }
    @Then("the select project page is displayed")
    public void theSelectProjectPageIsDisplayed(){
        Assert.assertTrue(manPage.selectProjectIsDisplayed());
    }
    @When("the user select all projects")
    public void theUserSelectAllProjects(){
        manPage.selectAll();
    }
    @Then("the overview of new user is displayed")
    public void theOverviewIsDisplayed(){
        Assert.assertTrue(manPage.overviewDisplay());
    }
    @When("the user clicks the save button")
    public void theUserClicksTheSaveButton(){
        manPage.clickSave();
    }
    @Then("the new user information is displayed")
    public void theNewUserInformationIsDisplayed(){
        Assert.assertTrue(manPage.userInfoDisplay());
    }
}
