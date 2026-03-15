package com.ficusroot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Page Object Model for Automation Exercise Login Page
 * 
 * This class encapsulates all UI elements and interactions for the login page
 * following the Page Object Model design pattern.
 * 
 * URL: https://automationexercise.com/login
 */
public class LoginPageObject {
    
    private WebDriver driver;
    private WebDriverWait wait;
    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);
    
    // ============================================================
    // PAGE ELEMENT LOCATORS - Using @FindBy annotations
    // ============================================================
    
    /**
     * Username/Email input field
     */
    @FindBy(xpath = "//input[@data-qa='login-email']")
    private WebElement usernameField;
    
    /**
     * Password input field
     */
    @FindBy(xpath = "//input[@data-qa='login-password']")
    private WebElement passwordField;
    
    /**
     * Login button
     */
    @FindBy(xpath = "//button[@data-qa='login-button']")
    private WebElement loginButton;
    
    /**
     * Error message container (for login errors)
     */
    @FindBy(xpath = "//p[contains(@class, 'error')] | //div[contains(@class, 'alert-danger')] | //p[@data-qa='error-message']")
    private WebElement errorMessage;
    
    /**
     * Logout link (appears after successful login)
     */
    @FindBy(xpath = "//a[@href='/logout']")
    private WebElement logoutLink;
    
    /**
     * Page title/heading
     */
    @FindBy(xpath = "//div[@class='login-form']/h2 | //h2[contains(text(), 'Login')]")
    private WebElement pageTitle;
    
    // ============================================================
    // CONSTRUCTOR
    // ============================================================
    
    /**
     * Constructor to initialize the Page Object
     * 
     * @param driver WebDriver instance
     */
    public LoginPageObject(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
        PageFactory.initElements(driver, this);
    }
    
    // ============================================================
    // PAGE NAVIGATION METHODS
    // ============================================================
    
    /**
     * Navigate to the login page
     */
    public void navigateToLoginPage() {
        driver.navigate().to("https://automationexercise.com/login");
        waitForPageToLoad();
    }
    
    /**
     * Get current page URL
     * 
     * @return Current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    /**
     * Wait for page to load completely
     */
    private void waitForPageToLoad() {
        try {
            wait.until(ExpectedConditions.visibilityOf(usernameField));
        } catch (Exception e) {
            // Page might not have loaded elements yet
        }
    }
    
    // ============================================================
    // USERNAME/EMAIL FIELD METHODS
    // ============================================================
    
    /**
     * Check if username field is displayed
     * 
     * @return true if field is displayed, false otherwise
     */
    public boolean isUsernameFieldDisplayed() {
        try {
            return usernameField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Enter username/email address
     * 
     * @param username Email address to enter
     */
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(usernameField));
        usernameField.clear();
        usernameField.sendKeys(username);
    }
    
    /**
     * Get the value of username field
     * 
     * @return Current value of username field
     */
    public String getUsernameValue() {
        return usernameField.getAttribute("value");
    }
    
    /**
     * Clear username field
     */
    public void clearUsernameField() {
        usernameField.clear();
    }
    
    // ============================================================
    // PASSWORD FIELD METHODS
    // ============================================================
    
    /**
     * Check if password field is displayed
     * 
     * @return true if field is displayed, false otherwise
     */
    public boolean isPasswordFieldDisplayed() {
        try {
            return passwordField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Enter password
     * 
     * @param password Password to enter
     */
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordField));
        passwordField.clear();
        passwordField.sendKeys(password);
    }
    
    /**
     * Get the value of password field
     * 
     * @return Current value of password field
     */
    public String getPasswordValue() {
        return passwordField.getAttribute("value");
    }
    
    /**
     * Clear password field
     */
    public void clearPasswordField() {
        passwordField.clear();
    }
    
    /**
     * Check password field type
     * 
     * @return Field type attribute
     */
    public String getPasswordFieldType() {
        return passwordField.getAttribute("type");
    }
    
    // ============================================================
    // LOGIN BUTTON METHODS
    // ============================================================
    
    /**
     * Check if login button is displayed
     * 
     * @return true if button is displayed, false otherwise
     */
    public boolean isLoginButtonDisplayed() {
        try {
            return loginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Check if login button is enabled
     * 
     * @return true if button is enabled, false otherwise
     */
    public boolean isLoginButtonEnabled() {
        try {
            return loginButton.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Click the login button
     */
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }
    
    /**
     * Get login button text
     * 
     * @return Button text
     */
    public String getLoginButtonText() {
        return loginButton.getText();
    }
    
    // ============================================================
    // ERROR MESSAGE METHODS
    // ============================================================
    
    /**
     * Check if error message is displayed
     * 
     * @return true if error message is visible, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get error message text
     * 
     * @return Error message content
     */
    public String getErrorMessageText() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    /**
     * Wait for error message to appear
     * 
     * @param timeoutSeconds Maximum time to wait in seconds
     * @return true if error message appears, false otherwise
     */
    public boolean waitForErrorMessage(int timeoutSeconds) {
        try {
            WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
            customWait.until(ExpectedConditions.visibilityOf(errorMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    // ============================================================
    // LOGOUT METHODS
    // ============================================================
    
    /**
     * Check if logout link is displayed (indicates successful login)
     * 
     * @return true if logout link is visible, false otherwise
     */
    public boolean isLogoutLinkDisplayed() {
        try {
            return logoutLink.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Wait for logout link to appear (indicates successful login)
     * 
     * @return true if logout link appears, false otherwise
     */
    public boolean waitForLogoutLink() {
        try {
            wait.until(ExpectedConditions.visibilityOf(logoutLink));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Click logout link
     */
    public void clickLogoutLink() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logoutLink.click();
    }
    
    // ============================================================
    // COMPOSITE ACTIONS / WORKFLOWS
    // ============================================================
    
    /**
     * Perform complete login action with username and password
     * 
     * @param username Email address
     * @param password Password
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
    
    /**
     * Perform login and wait for successful navigation
     * 
     * @param username Email address
     * @param password Password
     * @return true if login successful (logout link appears), false otherwise
     */
    public boolean loginAndVerify(String username, String password) {
        login(username, password);
        try {
            Thread.sleep(2000); // Wait for page navigation
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return waitForLogoutLink();
    }
    
    /**
     * Perform logout action
     */
    public void logout() {
        if (isLogoutLinkDisplayed()) {
            clickLogoutLink();
        }
    }
    
    /**
     * Verify login form is ready for interaction
     * 
     * @return true if all form elements are visible, false otherwise
     */
    public boolean isLoginFormReady() {
        return isUsernameFieldDisplayed() && 
               isPasswordFieldDisplayed() && 
               isLoginButtonDisplayed() &&
               isLoginButtonEnabled();
    }
    
    // ============================================================
    // PAGE TITLE / HEADING METHODS
    // ============================================================
    
    /**
     * Check if page title is displayed
     * 
     * @return true if title is visible, false otherwise
     */
    public boolean isPageTitleDisplayed() {
        try {
            return pageTitle.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Get page title text
     * 
     * @return Page title/heading
     */
    public String getPageTitle() {
        try {
            return pageTitle.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
