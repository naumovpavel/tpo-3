package com.wiftwift.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SitesPage extends BasePage {
    private static final By ADD_SITE_BUTTON = By.xpath("//button[contains(text(), 'Add new site')]");
    private static final By WORDPRESS_OPTION = By.xpath("//a[@aria-label='Add WordPress.com site']");
    private static final By SEARCH_FIELD = By.xpath("//*[@id=\"search-component-search-0\"]");
    private static final By SELECT_DOMAIN_LATER_BUTTON = By.xpath("//button[contains(text(), 'Choose domain later')]");
    private static final By FREE_PLAN_BUTTON = By.xpath("//button[contains(text(), 'Start with Free')]");
    private static final By MY_HOME_HEADER = By.xpath("//h1[contains(text(), 'My Home')]");

    public SitesPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToSitesPage() {
        driver.get("https://wordpress.com/sites");
    }

    public void clickAddSiteButton() {
        click(ADD_SITE_BUTTON);
    }

    public void selectWordPressOption() {
        click(WORDPRESS_OPTION);
    }

    public void enterSearchTerm(String searchTerm) {
        type(SEARCH_FIELD, searchTerm);
    }

    public void clickSelectDomainLaterButton() {
        click(SELECT_DOMAIN_LATER_BUTTON);
    }

    public void selectFreePlan() {
        click(FREE_PLAN_BUTTON);
    }

    public String getMyHomeHeaderText() {
        return getText(MY_HOME_HEADER);
    }

    public boolean isMyHomeHeaderDisplayed() {
        return getMyHomeHeaderText().equals("My Home");
    }

    public void createNewSite(String searchTerm) {
        clickAddSiteButton();
        selectWordPressOption();
        enterSearchTerm(searchTerm);
        clickSelectDomainLaterButton();
        selectFreePlan();
    }
}
