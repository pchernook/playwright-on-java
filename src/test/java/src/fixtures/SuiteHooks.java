package src.fixtures;

import src.config.ConfigHub;
import src.engine.Runspace;
import src.pages.LoginPage;
import src.pages.CartPage;
import src.pages.InventoryPage;
import src.pages.ItemDetailsPage;
import com.microsoft.playwright.Page;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeSuite;

public class SuiteHooks  {
    protected Page page;
    private LoginPage loginPage;
    private CartPage cartPage;
    private InventoryPage inventoryPage;
    private ItemDetailsPage itemDetailsPage;

    @BeforeSuite(alwaysRun = true)
    public void suiteStart(){
        Runspace.start();
    }

    @BeforeMethod(alwaysRun = true)
    public void testStart(){
        page = Runspace.newPage();
        page.navigate(ConfigHub.get().baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void testStop(){
        if (page != null && !page.isClosed()) {
            page.close();
        }
    }

    @AfterSuite(alwaysRun = true)
    public void suiteStop(){
        Runspace.stop();
    }

    // Page object methods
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
}
