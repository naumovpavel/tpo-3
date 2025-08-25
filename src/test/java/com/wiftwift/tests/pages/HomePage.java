package com.wiftwift.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private static final By LOGIN_BUTTON = By.xpath("//*[@id=\"wpcom-home\"]/main/nav/ul[2]/li[1]/a");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateTo(String url) {
        driver.get(url);
    }

    public LoginPage clickLoginButton() {
        click(LOGIN_BUTTON);
        return new LoginPage(driver);
    }
}
