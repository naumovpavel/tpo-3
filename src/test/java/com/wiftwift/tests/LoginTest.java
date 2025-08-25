package com.wiftwift.tests;

import com.wiftwift.tests.pages.DashboardPage;
import com.wiftwift.tests.pages.HomePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @Test
    @DisplayName("User can successfully log in to WordPress.com")
    public void testLoginToWordPress() {
        String url = config.getProperty("wordpress.url");
        String email = config.getProperty("wordpress.email");
        String password = config.getProperty("wordpress.password");
        
        HomePage homePage = new HomePage(driver);
        homePage.navigateTo(url);
        
        DashboardPage dashboardPage = homePage
                .clickLoginButton()
                .login(email, password);
        
        assertTrue(dashboardPage.isUserLoggedIn(), "User should be logged in");
        assertTrue(dashboardPage.isUserLoggedInAs("naumovpasha"), "User should be logged in with correct username");
    }
}
