/*
package src.suites;

import src.config.ConfigHub;
import src.engine.Runspace;
import src.pages.LoginPage;
import src.pages.CartPage;
import src.pages.InventoryPage;
import src.pages.ItemDetailsPage;
import com.microsoft.playwright.Page;
import org.testng.annotations.*;

public class BaseTest {
    protected Page page;

    private LoginPage loginPage;
    private CartPage cartPage;
    private InventoryPage inventoryPage;
    private ItemDetailsPage itemDetailsPage;

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        System.out.println("Before Suite: Setting up test environment...");
        // Initialize and start Playwright browser
        Runspace.start();
        System.out.println("Browser and Playwright initialized successfully");
    }

    @BeforeTest(alwaysRun = true)
    public void beforeTest() {
        System.out.println("Before Test: Preparing for test execution...");
    }

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        System.out.println("Before Class: Setting up test class...");
        // Add any class-specific setup code here
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod() {
        System.out.println("Before Method: Preparing individual test...");
        // Get page instance and navigate to base URL
        page = Runspace.page();
        if (page == null || page.isClosed()) {
            page = Runspace.newPage();
        }
        page.navigate(ConfigHub.get().baseUrl());

        // Reset page objects for each test
        loginPage = null;
        cartPage = null;
        inventoryPage = null;
        itemDetailsPage = null;

        System.out.println("Navigated to: " + ConfigHub.get().baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        System.out.println("After Method: Cleaning up after test...");
        // Add any cleanup code after each test method
        // For example: clear cookies, local storage, etc.
        if (page != null && !page.isClosed()) {
            page.evaluate("() => { localStorage.clear(); sessionStorage.clear(); }");
        }
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        System.out.println("After Class: Cleaning up test class...");
        // Add any class-specific cleanup code here
    }

    @AfterTest(alwaysRun = true)
    public void afterTest() {
        System.out.println("After Test: Cleaning up after test execution...");
        // Add any test-specific cleanup code here
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        System.out.println("After Suite: Shutting down test environment...");
        // Close browser and cleanup Playwright resources
        Runspace.stop();
        System.out.println("Browser and Playwright closed successfully");
    }

    // Page object methods with lazy initialization
    protected LoginPage loginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(page);
        }
        return loginPage;
    }

    protected CartPage cartPage() {
        if (cartPage == null) {
            cartPage = new CartPage(page);
        }
        return cartPage;
    }

    protected InventoryPage inventoryPage() {
        if (inventoryPage == null) {
            inventoryPage = new InventoryPage(page);
        }
        return inventoryPage;
    }

    protected ItemDetailsPage itemDetailsPage() {
        if (itemDetailsPage == null) {
            itemDetailsPage = new ItemDetailsPage(page);
        }
        return itemDetailsPage;
    }

    // Utility methods for common test operations
    protected void takeScreenshot(String testName) {
        if (page != null) {
            byte[] screenshot = page.screenshot();
            System.out.println("Screenshot taken for test: " + testName);
            // You can save screenshot to file if needed
            if (page != null && !page.isClosed()) {
                try {
                    byte[] screenshot2 = page.screenshot();
                    System.out.println("Screenshot taken for test: " + testName);
                    // You can save screenshot to file if needed
                } catch (Exception e) {
                    System.out.println("Warning: Could not take screenshot - page may be closed: " + e.getMessage());
                }
                if (page != null) {
                    page.evaluate("() => { localStorage.clear(); sessionStorage.clear(); }");
                    System.out.println("Browser data cleared");
                }
            }
        }
    }
}*/
