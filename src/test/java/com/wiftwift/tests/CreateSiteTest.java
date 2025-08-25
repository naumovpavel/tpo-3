package com.wiftwift.tests;

import com.wiftwift.tests.pages.LoginPage;
import com.wiftwift.tests.pages.SitesPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateSiteTest extends BaseTest {

    @Test
    @DisplayName("User can successfully create a new WordPress.com site")
    public void testCreateNewWordPressSite() {
        String email = config.getProperty("wordpress.email");
        String password = config.getProperty("wordpress.password");
        String searchTerm = "test";
        
        SitesPage sitesPage = new SitesPage(driver);
        sitesPage.navigateToSitesPage();
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        sitesPage.createNewSite(searchTerm);
        
        assertTrue(sitesPage.isMyHomeHeaderDisplayed(), "My Home header should be displayed after site creation");
    }
}
