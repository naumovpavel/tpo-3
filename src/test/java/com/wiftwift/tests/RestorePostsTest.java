package com.wiftwift.tests;

import com.wiftwift.tests.pages.LoginPage;
import com.wiftwift.tests.pages.PostsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RestorePostsTest extends BaseTest {

    @Test
    @DisplayName("User can successfully restore posts from trash on WordPress.com")
    public void testRestorePostsFromTrash() {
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
        
        assertEquals("(1)", postsPage.getTrashCount(), "Trash count should be 1 before restoring posts");
        
        postsPage.navigateToTrash();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        postsPage.selectAllPosts();
        
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        postsPage.selectRestoreAction();
        postsPage.clickApplyButton();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        assertEquals("(1)", postsPage.getDraftCount(), "Posts count should be 1 after restoring posts");
    }
}
