package src.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import io.qameta.allure.Step;

public class InventoryPage extends BasePage {
    public InventoryPage(Page page){ super(page); }
    public Locator grid(){ return page.locator(".inventory_list"); }
    public Locator itemByName(String name){ return page.locator(".inventory_item").filter(new Locator.FilterOptions().setHasText(name)); }
    public Locator addToCartByName(String name){ return itemByName(name).locator("button:has-text('Add to cart')"); }
    public Locator removeByName(String name){ return itemByName(name).locator("button:has-text('Remove')"); }
    public Locator sortSelect(){ return page.locator(".product_sort_container"); }
    public Locator cartBadge(){ return page.locator(".shopping_cart_badge"); }
    @Step("Check inventory grid visible")
    public boolean isVisible(){ return grid().isVisible(); }
    @Step("Add '{name}' to cart")
    public void addItem(String name){ addToCartByName(name).click(); }
    @Step("Remove '{name}' from cart")
    public void removeItem(String name){ removeByName(name).click(); }
    @Step("Select sort option value={value}")
    public void sortBy(String value){ sortSelect().selectOption(value); }
}
