package com.ficusroot;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * Test Suite using the Page Object Model (POM) Pattern
 * 
 * This test class demonstrates best practices by using the LoginPageObject
 * to separate page elements and actions from test logic.
 */
public class LoginTestWithPOM {
    
    private WebDriver driver;
    private LoginPageObject loginPage;
    
    // Test data
    private static final String VALID_EMAIL = "kanchana@gmail.com";
    private static final String VALID_PASSWORD = "Havefun@456";
    
    // ============================================================
    // TEST SETUP & TEARDOWN
    // ============================================================
    
    @Before
    public void setUp() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST SETUP: Initializing WebDriver and Page Object");
        System.out.println("=".repeat(70));
        
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        // Initialize Page Object
        loginPage = new LoginPageObject(driver);
        
        // Navigate to login page
        loginPage.navigateToLoginPage();
        System.out.println("✓ WebDriver and LoginPageObject initialized successfully");
    }
    
    @After
    public void tearDown() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST TEARDOWN: Closing WebDriver");
        System.out.println("=".repeat(70));
        
        if (driver != null) {
            driver.quit();
            System.out.println("✓ WebDriver closed successfully");
        }
    }
    
    // ============================================================
    // TEST CASES
    // ============================================================
    
    /**
     * Test 1: Verify login page loads correctly
     */
    @Test
    public void testLoginPageLoadsSuccessfully() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("TEST 1: Verify Login Page Loads Successfully");
        System.out.println("-".repeat(70));
        
        try {
            // Step 1: Verify page title
            System.out.println("[Step 1] Checking page title...");
            assert loginPage.isPageTitleDisplayed() : "Page title not displayed";
            System.out.println("✓ Page title displayed: " + loginPage.getPageTitle());
            
            // Step 2: Verify login form is ready
            System.out.println("[Step 2] Verifying login form is ready...");
            assert loginPage.isLoginFormReady() : "Login form not ready";
            System.out.println("✓ Login form is ready for input");
            
            // Step 3: Verify all form elements are visible
            System.out.println("[Step 3] Checking form elements visibility...");
            assert loginPage.isUsernameFieldDisplayed() : "Username field not visible";
            System.out.println("  ✓ Username field visible");
            
            assert loginPage.isPasswordFieldDisplayed() : "Password field not visible";
            System.out.println("  ✓ Password field visible");
            
            assert loginPage.isLoginButtonDisplayed() : "Login button not visible";
            System.out.println("  ✓ Login button visible");
            
            // Step 4: Verify login button is enabled
            System.out.println("[Step 4] Verifying login button is enabled...");
            assert loginPage.isLoginButtonEnabled() : "Login button is not enabled";
            System.out.println("✓ Login button is enabled");
            
            System.out.println("\n✅ TEST PASSED: All assertions passed");
        } catch (AssertionError e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Test 2: Perform login with valid credentials
     */
    @Test
    public void testLoginWithValidCredentials() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("TEST 2: Login with Valid Credentials");
        System.out.println("-".repeat(70));
        
        try {
            // Step 1: Enter username
            System.out.println("[Step 1] Entering username: " + VALID_EMAIL);
            loginPage.enterUsername(VALID_EMAIL);
            System.out.println("✓ Username entered");
            
            // Step 2: Verify username was entered
            System.out.println("[Step 2] Verifying username value...");
            String enteredUsername = loginPage.getUsernameValue();
            assert enteredUsername.equals(VALID_EMAIL) : "Username not entered correctly";
            System.out.println("✓ Username verified: " + enteredUsername);
            
            // Step 3: Enter password
            System.out.println("[Step 3] Entering password");
            loginPage.enterPassword(VALID_PASSWORD);
            System.out.println("✓ Password entered");
            
            // Step 4: Verify password was entered
            System.out.println("[Step 4] Verifying password field...");
            String passwordType = loginPage.getPasswordFieldType();
            assert passwordType.equals("password") : "Password field is not of type 'password'";
            System.out.println("✓ Password field type verified: " + passwordType);
            
            // Step 5: Verify login button is ready
            System.out.println("[Step 5] Verifying login button is clickable...");
            assert loginPage.isLoginButtonDisplayed() : "Login button not visible";
            assert loginPage.isLoginButtonEnabled() : "Login button not enabled";
            System.out.println("✓ Login button is ready");
            
            // Step 6: Click login button
            System.out.println("[Step 6] Clicking login button...");
            loginPage.clickLoginButton();
            System.out.println("✓ Login button clicked");
            
            // Step 7: Wait for page navigation and verify
            System.out.println("[Step 7] Waiting for page navigation...");
            Thread.sleep(3000);
            String currentUrl = loginPage.getCurrentUrl();
            System.out.println("✓ Redirected to: " + currentUrl);
            assert !currentUrl.contains("login") : "Still on login page after login attempt";
            System.out.println("✓ Successfully navigated away from login page");
            
            System.out.println("\n✅ TEST PASSED: All assertions passed");
        } catch (Exception e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage());
            throw new AssertionError("Test failed: " + e.getMessage(), e);
        }
    }
    
    /**
     * Test 3: Test email field interaction
     */
    @Test
    public void testEmailFieldInteraction() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("TEST 3: Email Field Interaction");
        System.out.println("-".repeat(70));
        
        try {
            // Step 1: Verify email field is displayed
            System.out.println("[Step 1] Verifying email field is displayed...");
            assert loginPage.isUsernameFieldDisplayed() : "Email field not displayed";
            System.out.println("✓ Email field is displayed");
            
            // Step 2: Enter test email
            System.out.println("[Step 2] Entering test email...");
            loginPage.enterUsername("test@example.com");
            System.out.println("✓ Test email entered");
            
            // Step 3: Verify email value
            System.out.println("[Step 3] Verifying email value...");
            String email = loginPage.getUsernameValue();
            assert email.equals("test@example.com") : "Email not entered correctly";
            System.out.println("✓ Email value verified: " + email);
            
            // Step 4: Clear email field
            System.out.println("[Step 4] Clearing email field...");
            loginPage.clearUsernameField();
            System.out.println("✓ Email field cleared");
            
            // Step 5: Verify email field is empty
            System.out.println("[Step 5] Verifying email field is empty...");
            String clearedEmail = loginPage.getUsernameValue();
            assert clearedEmail.isEmpty() : "Email field not cleared";
            System.out.println("✓ Email field is empty");
            
            System.out.println("\n✅ TEST PASSED: All assertions passed");
        } catch (AssertionError e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Test 4: Test password field interaction
     */
    @Test
    public void testPasswordFieldInteraction() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("TEST 4: Password Field Interaction");
        System.out.println("-".repeat(70));
        
        try {
            // Step 1: Verify password field is displayed
            System.out.println("[Step 1] Verifying password field is displayed...");
            assert loginPage.isPasswordFieldDisplayed() : "Password field not displayed";
            System.out.println("✓ Password field is displayed");
            
            // Step 2: Enter test password
            System.out.println("[Step 2] Entering test password...");
            loginPage.enterPassword("TestPassword123");
            System.out.println("✓ Test password entered");
            
            // Step 3: Verify password field type
            System.out.println("[Step 3] Verifying password field type...");
            String fieldType = loginPage.getPasswordFieldType();
            assert fieldType.equals("password") : "Field is not of type 'password'";
            System.out.println("✓ Password field type verified: " + fieldType);
            
            // Step 4: Clear password field
            System.out.println("[Step 4] Clearing password field...");
            loginPage.clearPasswordField();
            System.out.println("✓ Password field cleared");
            
            // Step 5: Verify password field is empty
            System.out.println("[Step 5] Verifying password field is empty...");
            String clearedPassword = loginPage.getPasswordValue();
            assert clearedPassword.isEmpty() : "Password field not cleared";
            System.out.println("✓ Password field is empty");
            
            System.out.println("\n✅ TEST PASSED: All assertions passed");
        } catch (AssertionError e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Test 5: Test login button properties
     */
    @Test
    public void testLoginButtonProperties() {
        System.out.println("\n" + "-".repeat(70));
        System.out.println("TEST 5: Login Button Properties");
        System.out.println("-".repeat(70));
        
        try {
            // Step 1: Verify button is displayed
            System.out.println("[Step 1] Verifying login button is displayed...");
            assert loginPage.isLoginButtonDisplayed() : "Login button not displayed";
            System.out.println("✓ Login button is displayed");
            
            // Step 2: Verify button is enabled
            System.out.println("[Step 2] Verifying login button is enabled...");
            assert loginPage.isLoginButtonEnabled() : "Login button not enabled";
            System.out.println("✓ Login button is enabled");
            
            // Step 3: Get button text
            System.out.println("[Step 3] Getting login button text...");
            String buttonText = loginPage.getLoginButtonText();
            assert !buttonText.isEmpty() : "Button text is empty";
            System.out.println("✓ Button text: " + buttonText);
            
            System.out.println("\n✅ TEST PASSED: All assertions passed");
        } catch (AssertionError e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage());
            throw e;
        }
    }
}
