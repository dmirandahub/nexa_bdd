package com.nexa.stepsdefs;

import com.nexa.pages.DashboardPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class DashboardSteps {

    private final DashboardPage dashboardPage = new DashboardPage();

    @Then("the Admin Dashboard heading should be displayed")
    public void theAdminDashboardHeadingShouldBeDisplayed() {
        Assert.assertTrue(dashboardPage.isDashboardDisplayed(),
                "Admin Dashboard heading was not displayed after login.");
    }

    @Then("the Total Users widget should be displayed")
    public void theTotalUsersWidgetShouldBeDisplayed() {
        Assert.assertTrue(dashboardPage.isTotalUsersWidgetPresent(),
                "Total Users widget was not found on the dashboard.");
    }

    @Then("the Total Clients widget should be displayed")
    public void theTotalClientsWidgetShouldBeDisplayed() {
        Assert.assertTrue(dashboardPage.isTotalClientsWidgetPresent(),
                "Total Clients widget was not found on the dashboard.");
    }

    @Then("the Total Projects widget should be displayed")
    public void theTotalProjectsWidgetShouldBeDisplayed() {
        Assert.assertTrue(dashboardPage.isTotalProjectsWidgetPresent(),
                "Total Projects widget was not found on the dashboard.");
    }

    @Then("the {string} navigation menu item should be visible")
    public void theNavigationMenuItemShouldBeVisible(String menuItem) {
        Assert.assertTrue(dashboardPage.isNavItemVisible(menuItem),
                "Navigation menu item '" + menuItem + "' was not visible in the sidebar.");
    }

    @Then("the Activity Stream section should be displayed")
    public void theActivityStreamSectionShouldBeDisplayed() {
        Assert.assertTrue(dashboardPage.isActivityStreamPresent(),
                "Activity Stream section was not found on the dashboard.");
    }
}
