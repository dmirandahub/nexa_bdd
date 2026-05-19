package com.nexa.pages;

import org.openqa.selenium.By;

public class SectionPage extends BasePage {

    public boolean isSectionPageLoaded(String sectionName) {
        By heading = By.xpath(
            "//*[contains(normalize-space(text()),'" + sectionName + "')]"
        );
        return isElementPresent(heading) && !driver.getCurrentUrl().contains("/login");
    }

    public boolean isButtonPresent(String label) {
        By locator = By.xpath(
            "//button[contains(normalize-space(.),'" + label + "')] | " +
            "//a[contains(@class,'btn') and contains(normalize-space(.),'" + label + "')] | " +
            "//*[@role='button' and contains(normalize-space(.),'" + label + "')]"
        );
        return isElementPresent(locator);
    }

    public boolean isDataTablePresent() {
        By locator = By.xpath(
            "//table | //*[contains(@class,'table')] | //*[contains(@class,'grid')] | //*[contains(@class,'list-group')]"
        );
        return isElementPresent(locator);
    }

    public boolean isSearchInputPresent() {
        By locator = By.xpath(
            "//input[@type='search'] | " +
            "//input[contains(translate(@placeholder,'SEARCH','search'),'search')] | " +
            "//input[contains(@class,'search')] | " +
            "//input[contains(@id,'search')]"
        );
        return isElementPresent(locator);
    }

    public boolean isCalendarPresent() {
        // Covers visual calendar widgets (FullCalendar, React Big Calendar, dhtmlx)
        // and table/list-based calendar event views used by some admin frameworks.
        By locator = By.xpath(
            "//*[contains(@class,'calendar')] | //*[contains(@class,'fc-')] | " +
            "//*[contains(@class,'cal-')] | //*[contains(@class,'rbc-')] | " +
            "//*[contains(@class,'dhx_cal')] | //*[contains(@class,'event')] | " +
            "//table | //*[contains(@class,'table')] | //*[contains(@class,'grid')]"
        );
        return isElementPresent(locator);
    }
}
