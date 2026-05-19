package com.nexa.stepsdefs;

import com.nexa.pages.SectionPage;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class SectionSteps {

    private final SectionPage sectionPage = new SectionPage();

    @Then("a data table should be displayed")
    public void aDataTableShouldBeDisplayed() {
        Assert.assertTrue(sectionPage.isDataTablePresent(),
                "No data table was found on the current section page.");
    }

    @Then("the {string} button should be present")
    public void theButtonShouldBePresent(String label) {
        Assert.assertTrue(sectionPage.isButtonPresent(label),
                "Button with label '" + label + "' was not found on the current section page.");
    }

    @Then("a search input should be displayed")
    public void aSearchInputShouldBeDisplayed() {
        Assert.assertTrue(sectionPage.isSearchInputPresent(),
                "No search input was found on the current section page.");
    }

    @Then("the calendar view should be displayed")
    public void theCalendarViewShouldBeDisplayed() {
        Assert.assertTrue(sectionPage.isCalendarPresent(),
                "No calendar view was found on the Calendar Management page.");
    }
}
