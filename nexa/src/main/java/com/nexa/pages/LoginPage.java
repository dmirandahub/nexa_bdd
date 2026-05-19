package com.nexa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LoginPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────
    // IMPORTANT: Verify these locators against the actual page in
    // Chrome DevTools (F12) before running tests.
    private final By usernameField  = By.id("username");
    private final By passwordField  = By.id("password");
    private final By advancedButton  = By.id("details-button");
    private final By proceedLink  = By.id("proceed-link");
    private final By loginButton    = By.cssSelector("button[type='submit']");
    private final By errorMessage   = By.xpath("//*[text()='Bad Credentials']");
    private final By dashboardTitle = By.cssSelector(".dashboard, .main-content, [class*='dashboard']");
    private final By authButton = By.id(":r4:");
    private final By loginText = By.id("root");
    private By logIn = By.xpath("//button[text()='LOGIN']");
    private final By clientDropdown = By.xpath("(//input[@role='combobox'])[1]");
    private final By projectDropdown = By.xpath("(//input[@role='combobox'])[2]");
    private By quickReports = By.xpath("//p[text()='Full Regression - Nexa Testing']");
    private By dashboard = By.xpath("//p[contains(@class,'MuiTypography') and normalize-space()='Quick Reports']");
    private By toolbarMenus = By.cssSelector("button[role='menuitem']");
    private By profileDropdownButton =  By.xpath("//button[@aria-label='Open settings']");
    private By dropdownItems = By.xpath("//ul/li");
    private By forgetPwLink = By.xpath("//*[@id=\"root\"]/div[2]/div/div/div[2]/div/form/div/a");
    private By forgetPwForm = By.xpath("//*[@id=\"root\"]/div[2]/div/div");
    private By logoutButton = By.xpath("//li[@role='menuitem' and .//p[text()='Logout']]");
    // ── Page Actions ──────────────────────────────────────────────
    public void open() {
        driver.get(com.nexa.config.ConfigManager.get("base.url"));
    }

    public void enterUsername(String username) {
        WebElement field = waitForVisible(usernameField);
        field.clear();
        field.sendKeys(username);
    }

    public void clickAdvancedButton() {
        System.out.print("this is advance button");
        waitForClickable(advancedButton).click();
    }

    public void overRideSecurity() {
        if (isElementPresent(advancedButton)) {
            waitForClickable(advancedButton).click();
            waitForClickable(proceedLink).click();
        }
    }

    public void enterPassword(String password) {
        WebElement field = waitForVisible(passwordField);
        field.clear();
        field.sendKeys(password);
    }

    public void clickLoginButton() {
        waitForClickable(loginButton).click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // ── Assertions (return state, never throw) ────────────────────
    public boolean isLoginSuccessful() {
        try {
            // Wait for URL to change away from login page
            return wait.until(d ->
                    !d.getCurrentUrl().contains("/login")
                            || isElementPresent(dashboardTitle));
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            return waitForVisible(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorText() {
        try {
            return waitForVisible(errorMessage).getText().trim();
        } catch (Exception e) {
            return "";
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    public boolean correctDisplay() {
        try {
            return waitForVisible(usernameField).isDisplayed()
                    && waitForVisible(passwordField).isDisplayed()
                    && waitForVisible(loginButton).isDisplayed()
                    && waitForVisible(loginText).isDisplayed()
                    && waitForVisible(forgetPwLink).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    public void selectClient() {
        WebElement dropdown = waitForClickable(clientDropdown);
        dropdown.click();
        dropdown.sendKeys("Full Regression");
        By listBox = By.xpath("//ul[@role='listbox']");
        waitForVisible(listBox);
        By option =
                By.xpath("//li[contains(normalize-space(),'Full Regression')]");
        waitForClickable(option).click();
        waitForVisible(projectDropdown);
    }

    public void selectProject() {
        WebElement dropdown = waitForClickable(projectDropdown);
        dropdown.click();
        dropdown.sendKeys("Nexa Testing");
        By listBox = By.xpath("//ul[@role='listbox']");
        waitForVisible(listBox);
        By option = By.xpath("//li[contains(normalize-space(),'Nexa Testing')]");
        waitForVisible(option);
        waitForClickable(option).click();
        waitForClickable(logIn).click();
    }
    public void quickReportsVisibility(){
        Assert.assertTrue(
            waitForVisible(quickReports).isDisplayed()
        );
    }
    public void dashboardVisibility() {
        WebElement dashboardElement = waitForVisible(dashboard);
        Assert.assertTrue(dashboardElement.isDisplayed(),
                "Dashboard is not visible");
    }
//    public boolean headerMenu(){
//            List<String> expectedMenus = Arrays.asList(
//                    "DASHBOARD",
//                    "MANAGEMENT",
//                    "REQUIREMENT",
//                    "TESTING",
//                    "ISSUES"
//            );
//            List<WebElement> menuElements = driver.findElements(toolbarMenus);
//            List<String> actualMenus = new ArrayList<>();
//            for (WebElement menu : menuElements) {
//                actualMenus.add(menu.getText().trim().toUpperCase());
//            }
//            return actualMenus.containsAll(expectedMenus);
//        }
        public void clickForgetPwLink(){
        WebElement link = waitForVisible(forgetPwLink);
        link.click();
    }
    public boolean isPwResetFormDisplayed(){
        WebElement form = waitForVisible(forgetPwForm);
        return form.isDisplayed();
    }
    public void clickAccountProfile(){
        WebElement accProfile = waitForClickable(profileDropdownButton);
        accProfile.click();
    }
    public void authButton(){
        WebElement button = waitForClickable(authButton);
        button.click();
    }
    public void clickLogout(){
        WebElement logout = waitForVisible(logoutButton);
        waitForClickable(logoutButton).click();

        // wait for login page to reappear
        wait.until(d -> d.getCurrentUrl().contains("/login")
                || isElementPresent(usernameField));
    }
    public boolean isLoginPageDisplayed() {
        try {
            wait.until(d -> d.getCurrentUrl().contains("/login"));
            return waitForVisible(usernameField).isDisplayed()
                    && waitForVisible(passwordField).isDisplayed()
                    && waitForVisible(loginButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean validateMenuButtons() {

        List<String> expectedMenus = Arrays.asList(
                "DASHBOARD",
                "MANAGEMENT",
                "REQUIREMENTS",
                "TESTING",
                "ISSUES"
        );

        List<WebElement> menuElements = driver.findElements(toolbarMenus);

        List<String> actualMenus = new ArrayList<>();

        for (WebElement menu : menuElements) {
            String text = menu.getText().trim().toUpperCase();
            if (!text.isEmpty()) {
                actualMenus.add(text);
            }
        }

        System.out.println("Expected: " + expectedMenus);
        System.out.println("Actual: " + actualMenus);

        return actualMenus.containsAll(expectedMenus)
                && expectedMenus.containsAll(actualMenus);
    }

}
