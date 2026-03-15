# LoginPageObject Quick Reference Guide

## Quick Start

### Initialize the Page Object:
```java
WebDriver driver = new ChromeDriver();
LoginPageObject loginPage = new LoginPageObject(driver);
loginPage.navigateToLoginPage();
```

### Simple Login:
```java
loginPage.enterUsername("user@example.com");
loginPage.enterPassword("password123");
loginPage.clickLoginButton();
```

### Verify Page is Ready:
```java
if (loginPage.isLoginFormReady()) {
    System.out.println("Form is ready!");
}
```

---

## All Available Methods

### 🔐 Username/Email Field Methods

| Method | Description | Returns |
|--------|-------------|---------|
| `enterUsername(String)` | Clear and enter email | void |
| `getUsernameValue()` | Get current email value | String |
| `clearUsernameField()` | Clear email field | void |
| `isUsernameFieldDisplayed()` | Check if field is visible | boolean |

**Example**:
```java
loginPage.enterUsername("test@example.com");
String email = loginPage.getUsernameValue(); // "test@example.com"
loginPage.clearUsernameField();
```

---

### 🔑 Password Field Methods

| Method | Description | Returns |
|--------|-------------|---------|
| `enterPassword(String)` | Clear and enter password | void |
| `getPasswordValue()` | Get current password value | String |
| `clearPasswordField()` | Clear password field | void |
| `getPasswordFieldType()` | Get field type attribute | String |
| `isPasswordFieldDisplayed()` | Check if field is visible | boolean |

**Example**:
```java
loginPage.enterPassword("SecurePass123");
String type = loginPage.getPasswordFieldType(); // "password"
loginPage.clearPasswordField();
```

---

### 🔘 Login Button Methods

| Method | Description | Returns |
|--------|-------------|---------|
| `clickLoginButton()` | Click the login button | void |
| `getLoginButtonText()` | Get button text/label | String |
| `isLoginButtonDisplayed()` | Check if button is visible | boolean |
| `isLoginButtonEnabled()` | Check if button is clickable | boolean |

**Example**:
```java
String buttonText = loginPage.getLoginButtonText(); // "Login"
if (loginPage.isLoginButtonEnabled()) {
    loginPage.clickLoginButton();
}
```

---

### ⚠️ Error Message Methods

| Method | Description | Returns |
|--------|-------------|---------|
| `getErrorMessageText()` | Get error message content | String |
| `isErrorMessageDisplayed()` | Check if error is visible | boolean |
| `waitForErrorMessage(int)` | Wait for error (timeout in seconds) | boolean |

**Example**:
```java
if (loginPage.waitForErrorMessage(5)) {
    String error = loginPage.getErrorMessageText();
    System.out.println("Error: " + error);
}
```

---

### 🚪 Logout Methods

| Method | Description | Returns |
|--------|-------------|---------|
| `clickLogoutLink()` | Click logout link | void |
| `isLogoutLinkDisplayed()` | Check if logout link visible | boolean |
| `waitForLogoutLink()` | Wait for logout link to appear | boolean |

**Example**:
```java
if (loginPage.waitForLogoutLink()) {
    System.out.println("Successfully logged in!");
    loginPage.clickLogoutLink();
}
```

---

### 📄 Page Title Methods

| Method | Description | Returns |
|--------|-------------|---------|
| `getPageTitle()` | Get page heading text | String |
| `isPageTitleDisplayed()` | Check if title is visible | boolean |

**Example**:
```java
String title = loginPage.getPageTitle(); // "Login to your account"
```

---

### 🔗 Navigation Methods

| Method | Description | Returns |
|--------|-------------|---------|
| `navigateToLoginPage()` | Navigate to login URL | void |
| `getCurrentUrl()` | Get current page URL | String |

**Example**:
```java
loginPage.navigateToLoginPage();
String url = loginPage.getCurrentUrl(); // URL of current page
```

---

### 🚀 Composite Action Methods

| Method | Description | Returns |
|--------|-------------|---------|
| `login(String, String)` | Enter credentials and click login | void |
| `loginAndVerify(String, String)` | Login and wait for success | boolean |
| `logout()` | Click logout if available | void |
| `isLoginFormReady()` | Check if all form elements ready | boolean |

**Example**:
```java
// Simple login
loginPage.login("user@example.com", "password123");

// Login with verification
if (loginPage.loginAndVerify("user@example.com", "password123")) {
    System.out.println("Login successful!");
}

// Logout
loginPage.logout();
```

---

## Common Test Scenarios

### ✅ Scenario 1: Verify Page Loads
```java
LoginPageObject loginPage = new LoginPageObject(driver);
loginPage.navigateToLoginPage();

assert loginPage.isLoginFormReady() : "Form not ready";
System.out.println("✓ Page loaded successfully");
```

### ✅ Scenario 2: Test Valid Login
```java
loginPage.login("kanchana@gmail.com", "Havefun@456");
Thread.sleep(2000);

assert loginPage.waitForLogoutLink() : "Login failed";
System.out.println("✓ Login successful");
```

### ✅ Scenario 3: Test Email Field
```java
loginPage.enterUsername("test@test.com");
String email = loginPage.getUsernameValue();

assert email.equals("test@test.com") : "Email not entered";
System.out.println("✓ Email field working");
```

### ✅ Scenario 4: Test Password Field
```java
loginPage.enterPassword("TestPass123");
String type = loginPage.getPasswordFieldType();

assert type.equals("password") : "Field type not 'password'";
System.out.println("✓ Password field is secure");
```

### ✅ Scenario 5: Test Complete Workflow
```java
loginPage.navigateToLoginPage();
assert loginPage.isLoginFormReady();

loginPage.enterUsername("test@example.com");
loginPage.enterPassword("password123");
loginPage.clickLoginButton();

Thread.sleep(3000);
if (loginPage.waitForLogoutLink()) {
    System.out.println("✓ Login complete");
    loginPage.logout();
}
```

---

## Error Handling

### Handling Missing Elements:
```java
try {
    if (loginPage.isUsernameFieldDisplayed()) {
        loginPage.enterUsername("test@example.com");
    } else {
        System.out.println("Username field not found");
    }
} catch (Exception e) {
    System.out.println("Error: " + e.getMessage());
}
```

### Waiting for Elements:
```java
// Wait for error message (up to 5 seconds)
if (loginPage.waitForErrorMessage(5)) {
    String error = loginPage.getErrorMessageText();
}

// Wait for logout link (indicates successful login)
if (loginPage.waitForLogoutLink()) {
    System.out.println("Successfully logged in");
}
```

### Timeout Handling:
```java
try {
    loginPage.clickLoginButton();
    // Give page time to load
    Thread.sleep(2000);
    
    if (loginPage.waitForLogoutLink()) {
        // Success
    } else {
        // Login might have failed
    }
} catch (InterruptedException e) {
    Thread.currentThread().interrupt();
}
```

---

## Page Element Locators

### Default Locators (with @FindBy):
```java
Email Field:    //input[@data-qa='login-email']
Password Field: //input[@data-qa='login-password']
Login Button:   //button[@data-qa='login-button']
Logout Link:    //a[@href='/logout']
Error Message:  //p[contains(@class, 'error')] | //div[contains(@class, 'alert-danger')]
Page Title:     //div[@class='login-form']/h2 | //h2[contains(text(), 'Login')]
```

### Alternative Locators (Fallback):
```java
Email Field:
  - //input[@id='email']
  - //input[contains(@placeholder, 'Email')]
  
Password Field:
  - //input[@id='passwd']
  - //input[contains(@placeholder, 'Password')]
  
Login Button:
  - //button[@type='submit']
  - //*[contains(text(), 'Login')]
```

---

## Best Practices When Using POM

### ✅ DO:
- Use meaningful method names that describe the action
- Return meaningful data types from methods
- Use explicit waits instead of Thread.sleep()
- Encapsulate all element locators in the POM
- Create high-level methods for common workflows

### ❌ DON'T:
- Expose WebElement objects directly
- Use hard-coded waits (Thread.sleep)
- Mix page logic with test logic
- Change locators in test files (always use POM)
- Create tests that depend on other tests

---

## File Locations

- **POM Class**: `src/main/java/com/ficusroot/LoginPageObject.java`
- **Test Runner**: `src/main/java/com/ficusroot/LoginTestWithPOMRunner.java`
- **JUnit Tests**: `src/test/java/com/ficusroot/LoginTestWithPOM.java`

---

## Running Tests

### Command Line:
```bash
# Run POM test suite
mvn exec:java -Dexec.mainClass="com.ficusroot.LoginTestWithPOMRunner"

# Run JUnit tests
mvn test -Dtest=LoginTestWithPOM

# Compile and run
mvn clean compile && mvn exec:java -Dexec.mainClass="com.ficusroot.LoginTestWithPOMRunner"
```

---

## Timeout & Defaults

**Default Wait Timeout**: 10 seconds  
**Override**: Can be adjusted in constructor or method parameters

```java
// Default constructor uses 10-second timeout
LoginPageObject loginPage = new LoginPageObject(driver);

// Custom wait in method
loginPage.waitForErrorMessage(5); // Wait 5 seconds for error
```

---

## Support & Documentation

- **Main Documentation**: `POM_IMPLEMENTATION_SUMMARY.md`
- **Project README**: Check project documentation
- **JavaDoc**: All methods have documentation in the source code

---

**Version**: 1.0  
**Last Updated**: March 15, 2026  
**Project**: SeleniumMCP
