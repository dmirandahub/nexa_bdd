package com.nexa.stepsdefs;

import com.nexa.pages.LoginPage;
import io.cucumber.java.en.*;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import io.cucumber.java.en.Then;

@Slf4j
public class LoginSteps {

    public final LoginPage loginPage = new LoginPage();

    @Given("the user is on the Nexa login page")
    public void theUserIsOnTheNexaLoginPage() {
        loginPage.open();
        loginPage.overRideSecurity();
    }

    @When("the user enters username {string} and password {string}")
    public void theUserEntersCredentials(String username, String password) {
        System.out.println("User is logging in using user and pass");
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("the user enters username and password")
    public void the_user_enters_username_and_password() {
        System.out.println("test");
        throw new io.cucumber.java.PendingException();
    }

    @When("the user clicks the Login button")
    public void theUserClicksLoginButton() {
        System.out.println("Click login button");
        loginPage.clickLoginButton();
    }

    @Then("the user should be redirected to the dashboard")
    public void userShouldBeRedirectedToDashboard() {
        System.out.println("Assert Dashboard is displayed");
        Assert.assertTrue(
                loginPage.isLoginSuccessful(),
                "Expected redirect to dashboard but login was unsuccessful. URL: "
                        + loginPage.getCurrentUrl()
        );
    }

    @Then("the login page should no longer be displayed")
    public void loginPageShouldNotBeDisplayed() {
        System.out.println("Login is not displayed");
        Assert.assertFalse(
                loginPage.getCurrentUrl().contains("/login"),
                "User is still on the login page: " + loginPage.getCurrentUrl()
        );
    }
    @Then("an error message should be displayed")
    public void errorMessageShouldBeDisplayed() {
        Assert.assertTrue(
                loginPage.isErrorDisplayed(),
                "Expected an error message but none was found"
        );
    }

    @Then("the user should remain on the login page")
    public void userShouldRemainOnLoginPage() {
        Assert.assertTrue(
                loginPage.getCurrentUrl().contains("/login"),
                "Expected user to remain on login page. Current URL: "
                        + loginPage.getCurrentUrl()
        );
    }

    @When("the user bypass the security page")
    public void the_user_bypass_the_security_page() {
        loginPage.open();
        loginPage.overRideSecurity();
    }
    @Then("the user is on the login page")
    public void theUserIsOnTheLoginPage(){
        Assert.assertTrue(loginPage.isLoginPageDisplayed());
    }
    @Then("the log in page is displayed correctly")
    public void theLoginPageIsDisplayedCorrectly() {
       Assert.assertTrue(loginPage.correctDisplay(),
               "log in page is displayed completely and correctly");
    }
    @When("the user selects client and project")
    public  void theUserSelectsClientAndProject(){
        loginPage.selectClient();
        loginPage.selectProject();
    }
    @Then("the user opens Quick Reports Dashboard")
    public void theUserOpensQuickReportsDashboard(){
        loginPage.quickReportsVisibility();
    }
    @When("the user clicks authenticate button")
    public void theUserClicksAuthenticateButton(){
        loginPage.authButton();
    }
    @When("the user clicks forget password link")
    public void theUserClicksForgetPasswordLink(){
        loginPage.clickForgetPwLink();
    }
    @Then("the forgot password form is displayed")
    public void forgotPasswordPageIsDisplayed(){
        Assert.assertTrue(loginPage.isPwResetFormDisplayed(),
                "the password reset form is displayed");
    }
    @When("the user fill out the forgot password form with username {string}")
    public void userFillOutTheForgotPwForm(String username){
        loginPage.enterUsername(username);
        loginPage.clickLoginButton();
    }

    @When("the user navigate to account setting")
    public void theUserNavigateToAccountSetting(){
        loginPage.clickAccountProfile();
    }

    @When("the user clicks the logout button")
    public void theUserClicksTheLogoutButton(){
        loginPage.clickLogout();
    }

    @Then("the menu buttons are displayed correctly")
    public void theMenuButtonIsDisplayedCorrectly(){
        Assert.assertTrue(
                loginPage.validateMenuButtons(),
                "Menu buttons are incorrect or incomplete"
        );
    }

}


