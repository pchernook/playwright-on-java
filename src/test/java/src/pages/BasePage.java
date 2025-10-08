package src.pages;

import com.microsoft.playwright.Page;

public class BasePage {
    protected final Page page;
    protected BasePage(Page page) { this.page = page; }
    public String title(){ return page.title(); }
}
