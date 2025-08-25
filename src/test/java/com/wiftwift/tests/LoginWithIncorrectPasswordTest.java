package com.wiftwift.tests;

import com.wiftwift.tests.pages.HomePage;
import com.wiftwift.tests.pages.LoginPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LoginWithIncorrectPasswordTest extends BaseTest {

    @Test
    @DisplayName("User cannot log in with incorrect password and sees error message")
    public void testLoginWithIncorrectPassword() {
        String url = config.getProperty("wordpress.url");
        String email = config.getProperty("wordpress.email");
        String incorrectPassword = "bad";
        
        HomePage homePage = new HomePage(driver);
        homePage.navigateTo(url);
        
        LoginPage loginPage = homePage
                .clickLoginButton()
                .attemptLoginWithIncorrectPassword(email, incorrectPassword);
        
        assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        
        String expectedErrorMessage = "It seems you entered an incorrect password. Want to get a login link via email?";
        String actualErrorMessage = loginPage.getErrorMessageText();
        
        assertTrue(actualErrorMessage.contains(expectedErrorMessage), 
                "Error message should indicate incorrect password");
        assertTrue(actualErrorMessage.contains("login link"), 
                "Error message should contain a link to get a login link via email");
    }
}
