package com.wiftwift.tests;

import com.wiftwift.tests.pages.LoginPage;
import com.wiftwift.tests.pages.PostsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeletePostsTest extends BaseTest {

    @Test
    @DisplayName("User can successfully delete all posts on WordPress.com")
    public void testDeleteAllPosts() {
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
        
        postsPage.selectAllPosts();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        postsPage.selectMoveToTrashAction();
        postsPage.clickApplyButton();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Posts count: " + postsPage.getPostsCount());
        
        assertEquals("(0)", postsPage.getPostsCount(), "Posts count should be 0 after deleting all posts");
    }
}
