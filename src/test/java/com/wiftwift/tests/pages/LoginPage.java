package com.wiftwift.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.NoSuchElementException;

public class LoginPage extends BasePage {
    private static final By EMAIL_FIELD = By.xpath("//*[@id=\"usernameOrEmail\"]");
    private static final By CONTINUE_BUTTON = By.xpath("//*[@id=\"primary\"]/div/div[2]/div/div/main/div/div/form/div[1]/div[2]/button");
    private static final By PASSWORD_FIELD = By.xpath("//*[@id=\"password\"]");
    private static final By LOGIN_BUTTON = By.xpath("//*[@id=\"primary\"]/div/div[2]/div/div/main/div/div/form/div[1]/div[2]/button");
    private static final By ERROR_MESSAGE = By.xpath("//*[@id=\"primary\"]/div/div[2]/div/div/main/div/div/form/div[1]/div[1]/div/div[2]/span/p");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage enterEmail(String email) {
        type(EMAIL_FIELD, email);
        return this;
    }

    public LoginPage clickContinueButton() {
        click(CONTINUE_BUTTON);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(PASSWORD_FIELD, password);
        return this;
    }

    public DashboardPage clickLoginButton() {
        click(LOGIN_BUTTON);
        return new DashboardPage(driver);
    }

    public DashboardPage login(String email, String password) {
        enterEmail(email);
        clickContinueButton();
        enterPassword(password);
        return clickLoginButton();
    }
    
    public LoginPage attemptLoginWithIncorrectPassword(String email, String incorrectPassword) {
        enterEmail(email);
        clickContinueButton();
        enterPassword(incorrectPassword);
        clickLoginButtonExpectingError();
        return this;
    }
    
    public LoginPage clickLoginButtonExpectingError() {
        click(LOGIN_BUTTON);
        return this;
    }
    
    public boolean isErrorMessageDisplayed() {
        try {
            return waitForElementVisible(ERROR_MESSAGE).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    public String getErrorMessageText() {
        return getText(ERROR_MESSAGE);
    }
}
