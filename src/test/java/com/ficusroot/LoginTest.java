package com.ficusroot;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;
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
 * Automated Login Test Case
 * Uses captured object locators from automation exercise website
 * 
 * Test Scenario: User login and logout flow
 */
public class LoginTest {
    private WebDriver driver;
    private List<TestStep> executedSteps = new ArrayList<>();
    
    /**
     * Object Locators captured from the website
     */
    private static final class Locators {
        // Email input field locator
        static final String EMAIL_FIELD = "//input[@data-qa='login-email']";
        
        // Password input field locator
        static final String PASSWORD_FIELD = "//input[@data-qa='login-password']";
        
        // Login button locator
        static final String LOGIN_BUTTON = "//button[@data-qa='login-button']";
        
        // Logout link locator
        static final String LOGOUT_LINK = "//a[@href='/logout']";
    }
    
    /**
     * Test Step record to track execution details
     */
    private static class TestStep {
        String stepNumber;
        String stepName;
        String elementLocator;
        String locatorType;
        String action;
        boolean status;
        
        TestStep(String stepNumber, String stepName, String elementLocator, String locatorType, String action) {
            this.stepNumber = stepNumber;
            this.stepName = stepName;
            this.elementLocator = elementLocator;
            this.locatorType = locatorType;
            this.action = action;
            this.status = false;
        }
        
        @Override
        public String toString() {
            String statusIcon = status ? "✓" : "✗";
            StringBuilder sb = new StringBuilder();
            sb.append("\n  [").append(stepNumber).append("] ").append(statusIcon).append(" ").append(stepName).append("\n");
            sb.append("      └─ Locator: ").append(elementLocator).append("\n");
            sb.append("      └─ Type: ").append(locatorType).append("\n");
            sb.append("      └─ Action: ").append(action).append("\n");
            return sb.toString();
        }
    }

    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        executedSteps.clear();
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Test Case: User Login with Valid Credentials
     * 
     * Prerequisites: User has valid login credentials
     * Expected Result: User should be logged in successfully and logout link should be visible
     */
    @Test
    public void testUserLoginWithValidCredentials() throws Exception {
        try {
            System.out.println("\n" + "═".repeat(75));
            System.out.println("TEST CASE: User Login with Valid Credentials");
            System.out.println("═".repeat(75));
            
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
            
            // Step 5: Verify logout link is visible (confirms successful login)
            executeStep("5", "Verify Logout Link Visible", Locators.LOGOUT_LINK, "XPath", () -> {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement logoutLink = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.xpath(Locators.LOGOUT_LINK))
                );
                if (!logoutLink.isDisplayed()) {
                    throw new AssertionError("Logout link is not displayed");
                }
            });
            
            // Step 6: Verify current URL contains the site domain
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
            
            // Print test execution summary
            printTestExecutionSummary();
            
            System.out.println("\n" + "═".repeat(75));
            System.out.println("TEST CASE PASSED ✓");
            System.out.println("═".repeat(75) + "\n");
            
        } catch (Exception e) {
            System.err.println("\n✗ TEST CASE FAILED: " + e.getMessage());
            e.printStackTrace();
            printTestExecutionSummary();
            throw e;
        }
    }

    /**
     * Test Case: Verify Email Field Locator
     * Tests that email field can be located and interacted with
     */
    @Test
    public void testEmailFieldLocator() throws Exception {
        try {
            System.out.println("\n" + "═".repeat(75));
            System.out.println("TEST CASE: Verify Email Field Locator");
            System.out.println("═".repeat(75));
            
            driver.navigate().to("https://automationexercise.com/login");
            Thread.sleep(2000);
            
            WebElement emailField = driver.findElement(By.xpath(Locators.EMAIL_FIELD));
            emailField.sendKeys("test@example.com");
            
            String value = emailField.getAttribute("value");
            assert value.equals("test@example.com") : "Email field value mismatch";
            
            System.out.println("\n✓ Email field locator verified: " + Locators.EMAIL_FIELD);
            System.out.println("✓ Successfully entered and verified email value");
            System.out.println("\n" + "═".repeat(75));
            System.out.println("TEST CASE PASSED ✓");
            System.out.println("═".repeat(75) + "\n");
            
        } catch (Exception e) {
            System.err.println("\n✗ TEST CASE FAILED: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Test Case: Verify Password Field Locator
     * Tests that password field can be located and interacted with
     */
    @Test
    public void testPasswordFieldLocator() throws Exception {
        try {
            System.out.println("\n" + "═".repeat(75));
            System.out.println("TEST CASE: Verify Password Field Locator");
            System.out.println("═".repeat(75));
            
            driver.navigate().to("https://automationexercise.com/login");
            Thread.sleep(2000);
            
            WebElement passwordField = driver.findElement(By.xpath(Locators.PASSWORD_FIELD));
            passwordField.sendKeys("TestPassword123");
            
            String type = passwordField.getAttribute("type");
            assert type.equals("password") : "Password field type is not 'password'";
            
            System.out.println("\n✓ Password field locator verified: " + Locators.PASSWORD_FIELD);
            System.out.println("✓ Password field type verified as 'password'");
            System.out.println("\n" + "═".repeat(75));
            System.out.println("TEST CASE PASSED ✓");
            System.out.println("═".repeat(75) + "\n");
            
        } catch (Exception e) {
            System.err.println("\n✗ TEST CASE FAILED: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Test Case: Verify Login Button Locator
     * Tests that login button can be located and is clickable
     */
    @Test
    public void testLoginButtonLocator() throws Exception {
        try {
            System.out.println("\n" + "═".repeat(75));
            System.out.println("TEST CASE: Verify Login Button Locator");
            System.out.println("═".repeat(75));
            
            driver.navigate().to("https://automationexercise.com/login");
            Thread.sleep(2000);
            
            WebElement loginButton = driver.findElement(By.xpath(Locators.LOGIN_BUTTON));
            assert loginButton.isDisplayed() : "Login button is not displayed";
            assert loginButton.isEnabled() : "Login button is not enabled";
            
            System.out.println("\n✓ Login button locator verified: " + Locators.LOGIN_BUTTON);
            System.out.println("✓ Login button is displayed and enabled");
            System.out.println("\n" + "═".repeat(75));
            System.out.println("TEST CASE PASSED ✓");
            System.out.println("═".repeat(75) + "\n");
            
        } catch (Exception e) {
            System.err.println("\n✗ TEST CASE FAILED: " + e.getMessage());
            throw e;
        }
    }

    /**
     * Helper method to execute and track test steps
     */
    private void executeStep(String stepNum, String stepName, String locator, String locatorType, StepAction action) throws Exception {
        TestStep step = new TestStep(stepNum, stepName, locator, locatorType, "Automated Action");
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

    /**
     * Functional interface for step actions
     */
    @FunctionalInterface
    private interface StepAction {
        void execute() throws Exception;
    }

    /**
     * Print test execution summary with all steps and locators
     */
    private void printTestExecutionSummary() {
        System.out.println("\n" + "┌" + "─".repeat(73) + "┐");
        System.out.println("│" + " ".repeat(20) + "TEST EXECUTION SUMMARY" + " ".repeat(32) + "│");
        System.out.println("└" + "─".repeat(73) + "┘");
        
        int passedSteps = 0;
        int failedSteps = 0;
        
        for (TestStep step : executedSteps) {
            System.out.println(step.toString());
            if (step.status) {
                passedSteps++;
            } else {
                failedSteps++;
            }
        }
        
        System.out.println("\n┌" + "─".repeat(73) + "┐");
        System.out.println("│ Total Steps: " + executedSteps.size() + 
                          " | Passed: " + passedSteps + 
                          " | Failed: " + failedSteps + 
                          String.format("%" + (45 - String.valueOf(executedSteps.size()).length() - String.valueOf(passedSteps).length() - String.valueOf(failedSteps).length()) + "s", "") + "│");
        System.out.println("└" + "─".repeat(73) + "┘");
    }
}
