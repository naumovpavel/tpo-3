package com.wiftwift.tests;

import com.wiftwift.tests.pages.LoginPage;
import com.wiftwift.tests.pages.PostsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ViewPostsTest extends BaseTest {

    @Test
    @DisplayName("User can successfully view published posts on WordPress.com")
    public void testViewPublishedPosts() {
        String email = config.getProperty("wordpress.email");
        String password = config.getProperty("wordpress.password");
        
        PostsPage postsPage = new PostsPage(driver);
        postsPage.navigateToPostsAdminPage();
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        
        try {
            Thread.sleep(35000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String postsCount = postsPage.getPostsCount();
        System.out.println("Posts count: " + postsCount);
        
        assertEquals("(1)", postsCount, "Posts count should be 1 after creating a post");
    }
}
