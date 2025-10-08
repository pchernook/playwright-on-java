package src.suites.inventory;
import src.fixtures.SuiteHooks;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("E2E UI") @Feature("Inventory")
public class InventoryTests extends SuiteHooks {

  @Test
  @Story("Grid visible after login")
  public void gridVisible(){
    loginPage().signIn("standard_user","secret_sauce");
    Assert.assertTrue(inventoryPage().isVisible(), "Inventory grid visible");
  }

  @Test
  @Story("Open item details")
  public void openDetails(){
    loginPage().signIn("standard_user","secret_sauce");
    inventoryPage().itemByName("Sauce Labs Backpack").locator("a").first().click();
    Assert.assertTrue(itemDetailsPage().detailsVisible(), "Details block is visible");
  }

  @Test
  @Story("Sort by price high to low")
  public void sortHighToLow(){
    loginPage().signIn("standard_user","secret_sauce");
    inventoryPage().sortBy("hilo");
    Assert.assertTrue(inventoryPage().isVisible(), "After sort grid remains visible");
  }
}
