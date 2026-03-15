package com.ficusroot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Automated Login Test Runner
 * Uses captured object locators from automation exercise website
 */
public class LoginTestRunner {
    
    /**
     * Object Locators captured from the website
     */
    private static final class Locators {
        static final String EMAIL_FIELD = "//input[@data-qa='login-email']";
        static final String PASSWORD_FIELD = "//input[@data-qa='login-password']";
        static final String LOGIN_BUTTON = "//button[@data-qa='login-button']";
        static final String LOGOUT_LINK = "//a[@href='/logout']";
    }
    
    /**
     * Test Step record
     */
    private static class TestStep {
        String stepNumber;
        String stepName;
        String elementLocator;
        String locatorType;
        boolean status;
        
        TestStep(String stepNumber, String stepName, String elementLocator, String locatorType) {
            this.stepNumber = stepNumber;
            this.stepName = stepName;
            this.elementLocator = elementLocator;
            this.locatorType = locatorType;
            this.status = false;
        }
        
        @Override
        public String toString() {
            String statusIcon = status ? "✓" : "✗";
            return String.format("\n  [%s] %s %s\n      └─ Locator: %s\n      └─ Type: %s", 
                stepNumber, statusIcon, stepName, elementLocator, locatorType);
        }
    }
    
    private WebDriver driver;
    private List<TestStep> executedSteps;
    
    public LoginTestRunner() {
        executedSteps = new ArrayList<>();
    }
    
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        executedSteps.clear();
    }
    
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    /**
     * Test Case 1: User Login with Valid Credentials
     */
    public void testUserLoginWithValidCredentials() throws Exception {
        System.out.println("\n" + "═".repeat(75));
        System.out.println("TEST CASE 1: User Login with Valid Credentials");
        System.out.println("═".repeat(75));
        
        try {
            // Step 1: Navigate to login page
            executeStep("1", "Navigate to Login Page", "https://automationexercise.com/login", "URL Navigation", () -> {
                driver.navigate().to("https://automationexercise.com/login");
                Thread.sleep(2000);
            });
            
            // Step 2: Enter email address
            executeStep("2", "Enter Email Address", Locators.EMAIL_FIELD, "XPath", () -> {
                WebElement emailField = driver.findElement(By.xpath(Locators.EMAIL_FIELD));
                emailField.clear();
                emailField.sendKeys("kanchana@gmail.com");
                Thread.sleep(1000);
            });
            
            // Step 3: Enter password
            executeStep("3", "Enter Password", Locators.PASSWORD_FIELD, "XPath", () -> {
                WebElement passwordField = driver.findElement(By.xpath(Locators.PASSWORD_FIELD));
                passwordField.clear();
                passwordField.sendKeys("Havefun@456");
                Thread.sleep(1000);
            });
            
            // Step 4: Click login button
            executeStep("4", "Click Login Button", Locators.LOGIN_BUTTON, "XPath", () -> {
                WebElement loginButton = driver.findElement(By.xpath(Locators.LOGIN_BUTTON));
                loginButton.click();
                Thread.sleep(3000);
            });
            
            // Step 5: Verify logout link is visible
            executeStep("5", "Verify Logout Link Visible", Locators.LOGOUT_LINK, "XPath", () -> {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement logoutLink = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(Locators.LOGOUT_LINK))
                );
                if (!logoutLink.isDisplayed()) {
                    throw new AssertionError("Logout link is not displayed");
                }
            });
            
            // Step 6: Verify home page navigation
            executeStep("6", "Verify Home Page Navigation", "URL Verification", "Assertion", () -> {
                String currentUrl = driver.getCurrentUrl();
                if (!currentUrl.contains("automationexercise.com")) {
                    throw new AssertionError("Not on the expected website");
                }
                System.out.println("           Current URL: " + currentUrl);
            });
            
            // Step 7: Click logout button
            executeStep("7", "Click Logout Button", Locators.LOGOUT_LINK, "XPath", () -> {
                WebElement logoutLink = driver.findElement(By.xpath(Locators.LOGOUT_LINK));
                logoutLink.click();
                Thread.sleep(2000);
            });
            
            printTestExecutionSummary();
            System.out.println("\n" + "═".repeat(75));
            System.out.println("TEST CASE 1 PASSED ✓");
            System.out.println("═".repeat(75));
            
        } catch (Exception e) {
            System.err.println("\n✗ TEST CASE 1 FAILED: " + e.getMessage());
            printTestExecutionSummary();
            throw e;
        }
    }
    
    /**
     * Test Case 2: Verify Email Field Locator
     */
    public void testEmailFieldLocator() throws Exception {
        System.out.println("\n" + "═".repeat(75));
        System.out.println("TEST CASE 2: Verify Email Field Locator");
        System.out.println("═".repeat(75));
        
        try {
            driver.navigate().to("https://automationexercise.com/login");
            Thread.sleep(2000);
            
            executeStep("1", "Locate Email Field", Locators.EMAIL_FIELD, "XPath", () -> {
                WebElement emailField = driver.findElement(By.xpath(Locators.EMAIL_FIELD));
                emailField.sendKeys("test@example.com");
            });
            
            executeStep("2", "Verify Email Value", Locators.EMAIL_FIELD, "XPath", () -> {
                WebElement emailField = driver.findElement(By.xpath(Locators.EMAIL_FIELD));
                String value = emailField.getAttribute("value");
                if (!value.equals("test@example.com")) {
                    throw new AssertionError("Email field value mismatch");
                }
            });
            
            System.out.println("\n✓ Email field locator verified: " + Locators.EMAIL_FIELD);
            System.out.println("═".repeat(75));
            System.out.println("TEST CASE 2 PASSED ✓");
            System.out.println("═".repeat(75));
            
        } catch (Exception e) {
            System.err.println("\n✗ TEST CASE 2 FAILED: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Test Case 3: Verify Password Field Locator
     */
    public void testPasswordFieldLocator() throws Exception {
        System.out.println("\n" + "═".repeat(75));
        System.out.println("TEST CASE 3: Verify Password Field Locator");
        System.out.println("═".repeat(75));
        
        try {
            driver.navigate().to("https://automationexercise.com/login");
            Thread.sleep(2000);
            
            executeStep("1", "Locate Password Field", Locators.PASSWORD_FIELD, "XPath", () -> {
                WebElement passwordField = driver.findElement(By.xpath(Locators.PASSWORD_FIELD));
                String type = passwordField.getAttribute("type");
                if (!type.equals("password")) {
                    throw new AssertionError("Password field type is not 'password'");
                }
            });
            
            System.out.println("\n✓ Password field locator verified: " + Locators.PASSWORD_FIELD);
            System.out.println("═".repeat(75));
            System.out.println("TEST CASE 3 PASSED ✓");
            System.out.println("═".repeat(75));
            
        } catch (Exception e) {
            System.err.println("\n✗ TEST CASE 3 FAILED: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Test Case 4: Verify Login Button Locator
     */
    public void testLoginButtonLocator() throws Exception {
        System.out.println("\n" + "═".repeat(75));
        System.out.println("TEST CASE 4: Verify Login Button Locator");
        System.out.println("═".repeat(75));
        
        try {
            driver.navigate().to("https://automationexercise.com/login");
            Thread.sleep(2000);
            
            executeStep("1", "Locate Login Button", Locators.LOGIN_BUTTON, "XPath", () -> {
                WebElement loginButton = driver.findElement(By.xpath(Locators.LOGIN_BUTTON));
                if (!loginButton.isDisplayed()) {
                    throw new AssertionError("Login button is not displayed");
                }
                if (!loginButton.isEnabled()) {
                    throw new AssertionError("Login button is not enabled");
                }
            });
            
            System.out.println("\n✓ Login button locator verified: " + Locators.LOGIN_BUTTON);
            System.out.println("═".repeat(75));
            System.out.println("TEST CASE 4 PASSED ✓");
            System.out.println("═".repeat(75));
            
        } catch (Exception e) {
            System.err.println("\n✗ TEST CASE 4 FAILED: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Helper method to execute and track test steps
     */
    private void executeStep(String stepNum, String stepName, String locator, String locatorType, StepAction action) throws Exception {
        TestStep step = new TestStep(stepNum, stepName, locator, locatorType);
        try {
            action.execute();
            step.status = true;
            System.out.println("   ✓ STEP " + stepNum + " PASSED: " + stepName);
        } catch (Exception e) {
            step.status = false;
            System.out.println("   ✗ STEP " + stepNum + " FAILED: " + stepName);
            throw e;
        } finally {
            executedSteps.add(step);
        }
    }
    
    @FunctionalInterface
    private interface StepAction {
        void execute() throws Exception;
    }
    
    /**
     * Print test execution summary
     */
    private void printTestExecutionSummary() {
        System.out.println("\n" + "┌" + "─".repeat(73) + "┐");
        System.out.println("│" + " ".repeat(20) + "TEST EXECUTION SUMMARY" + " ".repeat(32) + "│");
        System.out.println("└" + "─".repeat(73) + "┘");
        
        int passedSteps = 0;
        for (TestStep step : executedSteps) {
            System.out.println(step.toString());
            if (step.status) passedSteps++;
        }
        
        System.out.println("\n┌" + "─".repeat(73) + "┐");
        System.out.println("│ Total Steps: " + executedSteps.size() + " | Passed: " + passedSteps + 
                          " | Failed: " + (executedSteps.size() - passedSteps) + 
                          String.format("%" + (47 - String.valueOf(executedSteps.size()).length() - 
                          String.valueOf(passedSteps).length()) + "s", "") + "│");
        System.out.println("└" + "─".repeat(73) + "┘");
    }
    
    public static void main(String[] args) {
        LoginTestRunner runner = new LoginTestRunner();
        int testsPassed = 0;
        int testsFailed = 0;
        
        try {
            // Test 1
            runner.setUp();
            try {
                runner.testUserLoginWithValidCredentials();
                testsPassed++;
            } catch (Exception e) {
                testsFailed++;
            }
            runner.tearDown();
            
            // Test 2
            runner.setUp();
            try {
                runner.testEmailFieldLocator();
                testsPassed++;
            } catch (Exception e) {
                testsFailed++;
            }
            runner.tearDown();
            
            // Test 3
            runner.setUp();
            try {
                runner.testPasswordFieldLocator();
                testsPassed++;
            } catch (Exception e) {
                testsFailed++;
            }
            runner.tearDown();
            
            // Test 4
            runner.setUp();
            try {
                runner.testLoginButtonLocator();
                testsPassed++;
            } catch (Exception e) {
                testsFailed++;
            }
            runner.tearDown();
            
            // Final Summary
            System.out.println("\n\n" + "╔" + "═".repeat(73) + "╗");
            System.out.println("║" + " ".repeat(18) + "TEST SUITE EXECUTION COMPLETE" + " ".repeat(27) + "║");
            System.out.println("╠" + "═".repeat(73) + "╣");
            System.out.println("║ Total Tests: " + (testsPassed + testsFailed) + 
                              " | Passed: " + testsPassed + 
                              " | Failed: " + testsFailed +
                              String.format("%" + (38 - String.valueOf(testsPassed + testsFailed).length() - 
                              String.valueOf(testsPassed).length()) + "s", "") + "║");
            System.out.println("╚" + "═".repeat(73) + "╝\n");
            
            if (testsFailed == 0) {
                System.out.println("✓ ALL TESTS PASSED SUCCESSFULLY!\n");
            } else {
                System.err.println("✗ SOME TESTS FAILED!\n");
                System.exit(1);
            }
            
        } catch (Exception e) {
            System.err.println("\n✗ TEST EXECUTION ERROR: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}

