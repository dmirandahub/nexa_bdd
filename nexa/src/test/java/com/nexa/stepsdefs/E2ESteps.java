package com.nexa.stepsdefs;

import com.nexa.pages.DashboardPage;
import com.nexa.pages.SectionPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class E2ESteps {

    private final DashboardPage dashboardPage = new DashboardPage();
    private final SectionPage sectionPage     = new SectionPage();

    @When("the user navigates to the {string} section")
    public void theUserNavigatesToSection(String section) {
        dashboardPage.clickNavItem(section);
    }

    @Then("the {string} page should be displayed")
    public void theSectionPageShouldBeDisplayed(String section) {
        Assert.assertTrue(
            sectionPage.isSectionPageLoaded(section),
            "Section page '" + section + "' did not load — heading not found or still on login page."
        );
    }
}
