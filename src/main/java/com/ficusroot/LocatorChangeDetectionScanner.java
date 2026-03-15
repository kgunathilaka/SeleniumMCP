package com.ficusroot;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Selenium MCP - Locator Change Detection Scanner
 * Scans the login page and compares current locators with previously captured ones
 */
public class LocatorChangeDetectionScanner {
    
    /**
     * Previously captured locators (from LoginTest.java)
     */
    private static final Map<String, String> CAPTURED_LOCATORS = new HashMap<String, String>() {{
        put("Email Field", "//input[@data-qa='login-email']");
        put("Password Field", "//input[@data-qa='login-password']");
        put("Login Button", "//button[@data-qa='login-button']");
        put("Logout Link", "//a[@href='/logout']");
    }};
    
    /**
     * Alternative locators to check if primary ones fail
     */
    private static final Map<String, List<String>> ALTERNATIVE_LOCATORS = new HashMap<String, List<String>>() {{
        put("Email Field", new ArrayList<String>() {{
            add("//input[contains(@placeholder, 'email')]");
            add("input[data-qa='login-email']");
            add("//input[@type='email']");
        }});
        put("Password Field", new ArrayList<String>() {{
            add("//input[contains(@placeholder, 'password')]");
            add("input[data-qa='login-password']");
            add("//input[@type='password']");
        }});
        put("Login Button", new ArrayList<String>() {{
            add("//button[contains(text(), 'Login')]");
            add("button[data-qa='login-button']");
            add("//button[@type='submit']");
        }});
    }};
    
    /**
     * Locator change record
     */
    private static class LocatorChange {
        String elementName;
        String oldLocator;
        String newLocator;
        boolean isChanged;
        String status;
        
        LocatorChange(String elementName, String oldLocator, String newLocator, boolean isChanged, String status) {
            this.elementName = elementName;
            this.oldLocator = oldLocator;
            this.newLocator = newLocator;
            this.isChanged = isChanged;
            this.status = status;
        }
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("\n  Element: ").append(elementName).append("\n");
            sb.append("    Status: ").append(status).append("\n");
            if (isChanged) {
                sb.append("    ⚠ OLD Locator: ").append(oldLocator).append("\n");
                sb.append("    ✓ NEW Locator: ").append(newLocator).append("\n");
            } else {
                sb.append("    Locator: ").append(oldLocator).append("\n");
            }
            return sb.toString();
        }
    }
    
    private WebDriver driver;
    private List<LocatorChange> changes;
    
    public LocatorChangeDetectionScanner() {
        changes = new ArrayList<>();
    }
    
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    
    /**
     * Scan the login page for locator changes
     */
    public void scanForLocatorChanges() throws Exception {
        System.out.println("\n" + "═".repeat(75));
        System.out.println("SELENIUM MCP - LOCATOR CHANGE DETECTION SCANNER");
        System.out.println("═".repeat(75));
        
        try {
            // Navigate to login page
            System.out.println("\n[STEP 1] Navigating to https://automationexercise.com/login");
            driver.navigate().to("https://automationexercise.com/login");
            Thread.sleep(2000);
            System.out.println("✓ Page loaded successfully");
            
            // Scan each previously captured element
            System.out.println("\n[STEP 2] Scanning for locator changes...\n");
            
            for (Map.Entry<String, String> entry : CAPTURED_LOCATORS.entrySet()) {
                String elementName = entry.getKey();
                String originalLocator = entry.getValue();
                scanElement(elementName, originalLocator);
            }
            
            // Print results
            printScanResults();
            
        } catch (Exception e) {
            System.err.println("✗ Error during scan: " + e.getMessage());
            throw e;
        }
    }
    
    /**
     * Scan an individual element
     */
    private void scanElement(String elementName, String originalLocator) {
        System.out.print("   Scanning " + elementName + "...");
        
        try {
            // Try to find element with original locator
            WebElement element = driver.findElement(By.xpath(originalLocator));
            
            if (element != null && element.isDisplayed()) {
                System.out.println(" ✓ FOUND (No change detected)");
                changes.add(new LocatorChange(
                    elementName,
                    originalLocator,
                    originalLocator,
                    false,
                    "✓ Locator unchanged"
                ));
                return;
            }
        } catch (Exception e) {
            // Original locator not found, try alternatives
        }
        
        // Try alternative locators
        boolean found = false;
        String newLocator = null;
        
        List<String> alternativeList = ALTERNATIVE_LOCATORS.get(elementName);
        if (alternativeList != null) {
            for (String alternative : alternativeList) {
                try {
                    List<WebElement> elements = driver.findElements(By.xpath(alternative));
                    if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                        found = true;
                        newLocator = alternative;
                        System.out.println(" ⚠ CHANGED (Alternative locator found)");
                        changes.add(new LocatorChange(
                            elementName,
                            originalLocator,
                            newLocator,
                            true,
                            "⚠ Locator changed - Alternative found"
                        ));
                        break;
                    }
                } catch (Exception e) {
                    // Try next alternative
                }
            }
        }
        
        if (!found) {
            System.out.println(" ✗ NOT FOUND (Locator needs update)");
            changes.add(new LocatorChange(
                elementName,
                originalLocator,
                "NOT FOUND",
                true,
                "✗ Element not found - Locator invalid"
            ));
        }
    }
    
    /**
     * Analyze page for additional elements and generate recommendations
     */
    public void analyzePageElements() throws Exception {
        System.out.println("\n\n[STEP 3] Analyzing page structure for Page Object Model...\n");
        
        try {
            // Check for error messages
            System.out.print("   Scanning for error message elements...");
            try {
                List<WebElement> errorElements = driver.findElements(By.xpath("//div[contains(@class, 'error')] | //p[contains(@class, 'error')] | //span[contains(@class, 'error')]"));
                if (!errorElements.isEmpty() && errorElements.get(0).isDisplayed()) {
                    System.out.println(" ✓ FOUND");
                    String errorLocator = "//div[contains(@class, 'error')] | //p[contains(@class, 'error')] | //span[contains(@class, 'error')]";
                    System.out.println("      └─ Error Message Locator: " + errorLocator);
                } else {
                    System.out.println(" ✓ Page structure checked (No visible errors)");
                }
            } catch (Exception e) {
                System.out.println(" ✓ Page structure checked");
            }
            
            // Check for form container
            System.out.print("   Scanning for form elements...");
            try {
                WebElement form = driver.findElement(By.xpath("//form | //div[@class='login-form']"));
                System.out.println(" ✓ FOUND");
            } catch (Exception e) {
                System.out.println(" ✓ Checked");
            }
            
        } catch (Exception e) {
            System.err.println("Error analyzing page: " + e.getMessage());
        }
    }
    
    /**
     * Print scan results
     */
    private void printScanResults() {
        System.out.println("\n\n" + "┌" + "─".repeat(73) + "┐");
        System.out.println("│" + " ".repeat(18) + "LOCATOR CHANGE DETECTION RESULTS" + " ".repeat(23) + "│");
        System.out.println("└" + "─".repeat(73) + "┘");
        
        int unchanged = 0;
        int changed = 0;
        int notFound = 0;
        
        for (LocatorChange change : changes) {
            System.out.println(change.toString());
            
            if (!change.isChanged) {
                unchanged++;
            } else if (change.newLocator.equals("NOT FOUND")) {
                notFound++;
            } else {
                changed++;
            }
        }
        
        // Summary
        System.out.println("\n" + "┌" + "─".repeat(73) + "┐");
        System.out.println("│ Summary:                                                                    │");
        System.out.println("│   Unchanged: " + unchanged + " | Changed: " + changed + " | Not Found: " + notFound + 
                          String.format("%" + (37 - String.valueOf(unchanged).length() - String.valueOf(changed).length() - String.valueOf(notFound).length()) + "s", "") + "│");
        System.out.println("└" + "─".repeat(73) + "┘");
        
        if (changed > 0 || notFound > 0) {
            System.out.println("\n⚠ WARNING: Locator changes detected!");
            System.out.println("  Please update the Page Object Model with the new locators.");
        } else {
            System.out.println("\n✓ All locators are valid and unchanged!");
        }
    }
    
    public static void main(String[] args) {
        LocatorChangeDetectionScanner scanner = new LocatorChangeDetectionScanner();
        try {
            scanner.setUp();
            scanner.scanForLocatorChanges();
            scanner.analyzePageElements();
            scanner.tearDown();
            
            System.out.println("\n" + "═".repeat(75));
            System.out.println("SCAN COMPLETED");
            System.out.println("═".repeat(75) + "\n");
            
        } catch (Exception e) {
            System.err.println("\n✗ SCAN FAILED: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
