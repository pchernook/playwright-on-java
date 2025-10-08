package src.pages;

import com.microsoft.playwright.Page;

public class ItemDetailsPage extends BasePage {
    public ItemDetailsPage(Page page){ super(page); }
    public boolean detailsVisible(){ return page.locator(".inventory_details").isVisible(); }
}
