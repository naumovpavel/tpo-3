package com.wiftwift.tests;

import com.wiftwift.tests.pages.LoginPage;
import com.wiftwift.tests.pages.PostsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PermanentDeletePostsTest extends BaseTest {

    @Test
    @DisplayName("User can permanently delete all posts from trash on WordPress.com")
    public void testPermanentlyDeletePostsFromTrash() {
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
        
        postsPage.navigateToTrash();
        
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        postsPage.selectAllPosts();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        postsPage.selectDeletePermanentlyAction();
        postsPage.clickApplyButton();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        assertEquals("(0)", postsPage.getPostsCount(), "Trash count should be 0 after permanently deleting all posts");
    }
}
