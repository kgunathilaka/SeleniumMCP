package com.ficusroot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Standalone Test Runner for LoginTestWithPOM
 * 
 * This runner demonstrates the Page Object Model pattern by executing
 * manual test scenarios using the LoginPageObject class.
 */
public class LoginTestWithPOMRunner {
    
    private static WebDriver driver;
    private static LoginPageObject loginPage;
    private static int totalTests = 0;
    private static int passedTests = 0;
    private static int failedTests = 0;
    
    public static void main(String[] args) {
        System.out.println("\n");
        System.out.println("╔═════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║         SELENIUM MCP - LOGIN TEST WITH PAGE OBJECT MODEL (POM)          ║");
        System.out.println("║                                                                           ║");
        System.out.println("║  This test suite demonstrates the Page Object Model pattern for          ║");
        System.out.println("║  maintainable, scalable Selenium test automation.                         ║");
        System.out.println("╚═════════════════════════════════════════════════════════════════════════╝");
        System.out.println();
        
        try {
            // Initialize WebDriver
            setupWebDriver();
            
            // Run test cases
            runTest1_LoginPageLoadsSuccessfully();
            runTest2_EmailFieldInteraction();
            runTest3_PasswordFieldInteraction();
            runTest4_LoginButtonProperties();
            
            // Close WebDriver
            teardownWebDriver();
            
        } catch (Exception e) {
            System.out.println("\n❌ Fatal error during test execution: " + e.getMessage());
            e.printStackTrace();
            teardownWebDriver();
            System.exit(1);
        }
        
        // Print final summary
        printSummary();
        System.exit(failedTests > 0 ? 1 : 0);
    }
    
    /**
     * Setup WebDriver and LoginPageObject
     */
    private static void setupWebDriver() {
        System.out.println("Setting up WebDriver and Page Object...\n");
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        loginPage = new LoginPageObject(driver);
        loginPage.navigateToLoginPage();
        System.out.println("✓ WebDriver initialized and navigated to login page\n");
    }
    
    /**
     * Close WebDriver
     */
    private static void teardownWebDriver() {
        if (driver != null) {
            try {
                System.out.println("\nClosing WebDriver...");
                driver.quit();
                System.out.println("✓ WebDriver closed successfully");
            } catch (Exception e) {
                System.out.println("❌ Error closing WebDriver: " + e.getMessage());
            }
        }
    }
    
    /**
     * Test 1: Verify login page loads correctly
     */
    private static void runTest1_LoginPageLoadsSuccessfully() {
        totalTests++;
        System.out.println("=".repeat(70));
        System.out.println("TEST 1: Verify Login Page Loads Successfully");
        System.out.println("=".repeat(70));
        
        try {
            System.out.println("[Step 1] Checking page title...");
            assert loginPage.isPageTitleDisplayed() : "Page title not displayed";
            System.out.println("✓ Page title displayed: " + loginPage.getPageTitle());
            
            System.out.println("[Step 2] Verifying login form is ready...");
            assert loginPage.isLoginFormReady() : "Login form not ready";
            System.out.println("✓ Login form is ready for input");
            
            System.out.println("[Step 3] Checking form elements visibility...");
            assert loginPage.isUsernameFieldDisplayed() : "Username field not visible";
            System.out.println("  ✓ Username field visible");
            
            assert loginPage.isPasswordFieldDisplayed() : "Password field not visible";
            System.out.println("  ✓ Password field visible");
            
            assert loginPage.isLoginButtonDisplayed() : "Login button not visible";
            System.out.println("  ✓ Login button visible");
            
            System.out.println("[Step 4] Verifying login button is enabled...");
            assert loginPage.isLoginButtonEnabled() : "Login button is not enabled";
            System.out.println("✓ Login button is enabled");
            
            System.out.println("\n✅ TEST PASSED\n");
            passedTests++;
        } catch (AssertionError e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage() + "\n");
            failedTests++;
        }
    }
    
    /**
     * Test 2: Test email field interaction
     */
    private static void runTest2_EmailFieldInteraction() {
        totalTests++;
        System.out.println("=".repeat(70));
        System.out.println("TEST 2: Email Field Interaction");
        System.out.println("=".repeat(70));
        
        try {
            System.out.println("[Step 1] Verifying email field is displayed...");
            assert loginPage.isUsernameFieldDisplayed() : "Email field not displayed";
            System.out.println("✓ Email field is displayed");
            
            System.out.println("[Step 2] Entering test email...");
            loginPage.enterUsername("test@example.com");
            System.out.println("✓ Test email entered");
            
            System.out.println("[Step 3] Verifying email value...");
            String email = loginPage.getUsernameValue();
            assert email.equals("test@example.com") : "Email not entered correctly";
            System.out.println("✓ Email value verified: " + email);
            
            System.out.println("[Step 4] Clearing email field...");
            loginPage.clearUsernameField();
            System.out.println("✓ Email field cleared");
            
            System.out.println("[Step 5] Verifying email field is empty...");
            String clearedEmail = loginPage.getUsernameValue();
            assert clearedEmail.isEmpty() : "Email field not cleared";
            System.out.println("✓ Email field is empty");
            
            System.out.println("\n✅ TEST PASSED\n");
            passedTests++;
        } catch (AssertionError e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage() + "\n");
            failedTests++;
        }
    }
    
    /**
     * Test 3: Test password field interaction
     */
    private static void runTest3_PasswordFieldInteraction() {
        totalTests++;
        System.out.println("=".repeat(70));
        System.out.println("TEST 3: Password Field Interaction");
        System.out.println("=".repeat(70));
        
        try {
            System.out.println("[Step 1] Verifying password field is displayed...");
            assert loginPage.isPasswordFieldDisplayed() : "Password field not displayed";
            System.out.println("✓ Password field is displayed");
            
            System.out.println("[Step 2] Entering test password...");
            loginPage.enterPassword("TestPassword123");
            System.out.println("✓ Test password entered");
            
            System.out.println("[Step 3] Verifying password field type...");
            String fieldType = loginPage.getPasswordFieldType();
            assert fieldType.equals("password") : "Field is not of type 'password'";
            System.out.println("✓ Password field type verified: " + fieldType);
            
            System.out.println("[Step 4] Clearing password field...");
            loginPage.clearPasswordField();
            System.out.println("✓ Password field cleared");
            
            System.out.println("[Step 5] Verifying password field is empty...");
            String clearedPassword = loginPage.getPasswordValue();
            assert clearedPassword.isEmpty() : "Password field not cleared";
            System.out.println("✓ Password field is empty");
            
            System.out.println("\n✅ TEST PASSED\n");
            passedTests++;
        } catch (AssertionError e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage() + "\n");
            failedTests++;
        }
    }
    
    /**
     * Test 4: Test login button properties
     */
    private static void runTest4_LoginButtonProperties() {
        totalTests++;
        System.out.println("=".repeat(70));
        System.out.println("TEST 4: Login Button Properties");
        System.out.println("=".repeat(70));
        
        try {
            System.out.println("[Step 1] Verifying login button is displayed...");
            assert loginPage.isLoginButtonDisplayed() : "Login button not displayed";
            System.out.println("✓ Login button is displayed");
            
            System.out.println("[Step 2] Verifying login button is enabled...");
            assert loginPage.isLoginButtonEnabled() : "Login button not enabled";
            System.out.println("✓ Login button is enabled");
            
            System.out.println("[Step 3] Getting login button text...");
            String buttonText = loginPage.getLoginButtonText();
            assert !buttonText.isEmpty() : "Button text is empty";
            System.out.println("✓ Button text: " + buttonText);
            
            System.out.println("\n✅ TEST PASSED\n");
            passedTests++;
        } catch (AssertionError e) {
            System.out.println("\n❌ TEST FAILED: " + e.getMessage() + "\n");
            failedTests++;
        }
    }
    
    /**
     * Print test summary
     */
    private static void printSummary() {
        float successRate = (totalTests > 0) ? ((float) passedTests / totalTests) * 100 : 0;
        
        System.out.println("\n");
        System.out.println("╔═════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                         TEST EXECUTION SUMMARY                           ║");
        System.out.println("╚═════════════════════════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  Total Tests:  " + totalTests);
        System.out.println("  Passed:       " + passedTests + " ✓");
        System.out.println("  Failed:       " + failedTests + (failedTests > 0 ? " ✗" : ""));
        System.out.println("  Success Rate: " + String.format("%.1f", successRate) + "%");
        System.out.println();
        
        System.out.println("╔═════════════════════════════════════════════════════════════════════════╗");
        if (failedTests == 0) {
            System.out.println("║                     ✅ ALL TESTS PASSED SUCCESSFULLY ✅                  ║");
        } else {
            System.out.println("║                      ❌ SOME TESTS FAILED - SEE DETAILS ABOVE ❌           ║");
        }
        System.out.println("╚═════════════════════════════════════════════════════════════════════════╝");
        System.out.println();
    }
}
