package com.wiftwift.tests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PostsPage extends BasePage {
    private static final By ADD_POST_LINK = By.xpath("//a[contains(text(), 'Add Post') or contains(text(), 'Add post') or contains(text(), 'New Post') or contains(text(), 'New post')]");
    private static final By BLOCK_INSERTER_BUTTON = By.xpath("//button[@aria-label='Block Inserter']");
    private static final By HEADING_OPTION = By.xpath("//button[@role='option' and contains(@class, 'editor-block-list-item-heading')]");
    private static final By PUBLISH_BUTTON = By.xpath("//button[contains(text(), 'Publish')]");
    private static final By CONFIRM_PUBLISH_BUTTON = By.xpath("//button[contains(@class, 'editor-post-publish-button') and not(contains(@class, 'editor-post-publish-panel__toggle'))]");
    private static final By SUCCESS_MESSAGE = By.xpath("//div[contains(@class, 'components-snackbar__content')]");
    private static final By SELECT_ALL_CHECKBOX = By.xpath("//input[starts-with(@id, 'cb-select-all')]");
    private static final By BULK_ACTION_DROPDOWN = By.xpath("//select[starts-with(@id, 'bulk-action-selector')]");
    private static final By MOVE_TO_TRASH_OPTION = By.xpath("//select[starts-with(@id, 'bulk-action-selector')]/option[@value='trash']");
    private static final By RESTORE_OPTION = By.xpath("//select[starts-with(@id, 'bulk-action-selector')]/option[@value='untrash']");
    private static final By DELETE_PERMANENTLY_OPTION = By.xpath("//select[starts-with(@id, 'bulk-action-selector')]/option[@value='delete']");
    private static final By APPLY_BUTTON = By.xpath("//input[starts-with(@id, 'doaction')]");
    private static final By POSTS_COUNT = By.xpath("//li[@class='all']/a/span[@class='count']");
    private static final By DRAFT_COUNT = By.xpath("//li[@class='draft']/a/span[@class='count']");
    private static final By TRASH_COUNT = By.xpath("//li[@class='trash']/a/span[@class='count']");
    private static final By TRASH_LINK = By.xpath("//a[contains(@href, 'post_status=trash')]");
    
    public PostsPage(WebDriver driver) {
        super(driver);
    }

    public void navigateToPostsPage() {
        driver.get("https://wordpress.com/posts/shop1051.wordpress.com");
    }
    
    public void navigateToPostsAdminPage() {
        driver.get("https://shop1051.wordpress.com/wp-admin/edit.php");
    }

    public void clickAddPost() {
        click(ADD_POST_LINK);
    }
    
    public void clickBlockInserter() {
        click(BLOCK_INSERTER_BUTTON);
    }
    
    public void clickHeadingOption() {
        click(HEADING_OPTION);
    }

    public void clickPublish() {
        click(PUBLISH_BUTTON);
    }

    public void clickConfirmPublish() {
        click(CONFIRM_PUBLISH_BUTTON);
    }

    public String getSuccessMessage() {
        return getText(SUCCESS_MESSAGE);
    }

    public boolean isPostPublished() {
        String message = getSuccessMessage();
        return message.contains("Post published");
    }

    public void createAndPublishPost(String title) {
        clickAddPost();
        clickBlockInserter();
        clickHeadingOption();
        clickPublish();
        clickConfirmPublish();
    }
    
    public void selectAllPosts() {
        click(SELECT_ALL_CHECKBOX);
    }
    
    public void selectMoveToTrashAction() {
        click(BULK_ACTION_DROPDOWN);
        click(MOVE_TO_TRASH_OPTION);
    }
    
    public void clickApplyButton() {
        click(APPLY_BUTTON);
    }
    
    public String getPostsCount() {
        return getText(POSTS_COUNT);
    }

    public String getDraftCount() {
        return getText(DRAFT_COUNT);
    }
    
    public String getTrashCount() {
        return getText(TRASH_COUNT);
    }
    
    public void navigateToTrash() {
        click(TRASH_LINK);
    }
    
    public void selectRestoreAction() {
        click(BULK_ACTION_DROPDOWN);
        click(RESTORE_OPTION);
    }
    
    public void selectDeletePermanentlyAction() {
        click(BULK_ACTION_DROPDOWN);
        click(DELETE_PERMANENTLY_OPTION);
    }
}
