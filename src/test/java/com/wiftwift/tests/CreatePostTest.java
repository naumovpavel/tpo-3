package com.wiftwift.tests;

import com.wiftwift.tests.pages.LoginPage;
import com.wiftwift.tests.pages.PostsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreatePostTest extends BaseTest {

    @Test
    @DisplayName("User can successfully create and publish a post on WordPress.com")
    public void testCreateAndPublishPost() {
        String email = config.getProperty("wordpress.email");
        String password = config.getProperty("wordpress.password");
        String postTitle = "test";
        
        PostsPage postsPage = new PostsPage(driver);
        postsPage.navigateToPostsPage();
        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        postsPage.createAndPublishPost(postTitle);
        
        assertTrue(postsPage.isPostPublished(), "Post should be published successfully");
        assertTrue(postsPage.getSuccessMessage().contains("Post published"), 
                "Success message should contain 'Post published' text");
    }
}
