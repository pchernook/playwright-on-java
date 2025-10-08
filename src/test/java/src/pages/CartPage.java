package src.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class CartPage extends BasePage {
    public CartPage(Page page){ super(page); }
    public Locator items(){ return page.locator(".cart_item"); }
    public Locator checkoutBtn(){ return page.locator("#checkout"); }
    @Step("Open cart page")
    public void open(){ page.click(".shopping_cart_link"); }
    public int count(){ return items().count(); }
    public void proceed(){ checkoutBtn().click(); }
}
