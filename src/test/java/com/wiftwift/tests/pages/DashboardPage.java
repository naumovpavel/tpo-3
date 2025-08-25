package com.wiftwift.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {
    private static final By USER_PROFILE_INDICATOR = By.xpath("//*[@id=\"header\"]/div[2]/div[5]/a/span/span");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getUserProfileText() {
        return getText(USER_PROFILE_INDICATOR);
    }

    public boolean isUserLoggedIn() {
        String welcomeText = getUserProfileText();
        return welcomeText.contains("Howdy");
    }

    public boolean isUserLoggedInAs(String username) {
        String welcomeText = getUserProfileText();
        return welcomeText.contains("Howdy") && welcomeText.contains(username);
    }
}
