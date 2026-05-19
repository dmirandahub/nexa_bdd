package com.nexa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DashboardPage extends BasePage {

    // ── Locators ──────────────────────────────────────────────────
    private final By dashboardHeading    = By.xpath("//*[contains(normalize-space(text()),'Admin Dashboard')]");
    private final By totalUsersWidget    = By.xpath("//*[contains(text(),'Total Users')]");
    private final By totalClientsWidget  = By.xpath("//*[contains(text(),'Total Clients')]");
    private final By totalProjectsWidget = By.xpath("//*[contains(text(),'Total Projects')]");
    private final By activityStream      = By.xpath("//*[contains(text(),'Activity Stream')]");

    // ── Assertions (return state, never throw) ────────────────────
    public boolean isDashboardDisplayed() {
        try {
            return isElementPresent(dashboardHeading) && !driver.getCurrentUrl().contains("/login");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTotalUsersWidgetPresent() {
        try {
            return isElementPresent(totalUsersWidget);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTotalClientsWidgetPresent() {
        try {
            return isElementPresent(totalClientsWidget);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTotalProjectsWidgetPresent() {
        try {
            return isElementPresent(totalProjectsWidget);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isActivityStreamPresent() {
        try {
            return isElementPresent(activityStream);
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isNavItemVisible(String label) {
        try {
            By locator = By.xpath(
                "//a[normalize-space(.)='" + label + "'] | " +
                "//*[normalize-space(text())='" + label + "']"
            );
            return isElementPresent(locator);
        } catch (Exception e) {
            return false;
        }
    }

    public void clickNavItem(String label) {
        By locator = By.xpath(
            "//a[normalize-space(.)='" + label + "'] | " +
            "//*[normalize-space(text())='" + label + "']"
        );
        // Wait for DOM presence only — the sidebar may still be in a loading/transition
        // state when the dashboard heading appears, so elementToBeClickable times out.
        // JS click bypasses CSS visibility and overlay checks.
        WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", el);
        js.executeScript("arguments[0].click();", el);
    }
}
