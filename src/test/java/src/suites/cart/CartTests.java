package src.suites.cart;
import src.fixtures.SuiteHooks;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("E2E UI") @Feature("Cart")
public class CartTests extends SuiteHooks {

  @Test
  @Story("Add multiple items")
  public void addTwoItems(){
    loginPage().signIn("standard_user","secret_sauce");
    inventoryPage().addItem("Sauce Labs Backpack");
    inventoryPage().addItem("Sauce Labs Bike Light");
    cartPage().open();
    Assert.assertTrue(cartPage().count() >= 2, "Two or more items in cart");
  }

  @Test
  @Story("Add single item")
  public void addBackpack(){
    loginPage().signIn("standard_user","secret_sauce");
    inventoryPage().addItem("Sauce Labs Backpack");
    cartPage().open();
    Assert.assertTrue(cartPage().count() >= 1, "At least one item in cart");
  }

  @Test
  @Story("Badge shows count")
  public void badgeIncreases(){
    loginPage().signIn("standard_user","secret_sauce");
    inventoryPage().addItem("Sauce Labs Backpack");
    String count = inventoryPage().cartBadge().textContent();
    Assert.assertEquals(count, "1", "Badge should be 1");
  }

  @Test
  @Story("Remove item")
  public void removeFromInventory(){
    loginPage().signIn("standard_user","secret_sauce");
    inventoryPage().addItem("Sauce Labs Backpack");
    inventoryPage().removeItem("Sauce Labs Backpack");
    cartPage().open();
    Assert.assertTrue(cartPage().count() == 0, "Cart is empty after removal");
  }
}
