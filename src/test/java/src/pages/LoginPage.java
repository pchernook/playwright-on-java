package src.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class LoginPage extends BasePage {
    public LoginPage(Page page){ super(page); }
    private Locator username(){ return page.locator("#user-name"); }
    private Locator password(){ return page.locator("#password"); }
    private Locator loginBtn(){ return page.locator("#login-button"); }
    private Locator error(){ return page.locator("[data-test='error']"); }

    @Step("Sign in as user: {user}")
    public void signIn(String user, String pass){
        username().fill(user);
        password().fill(pass);
        loginBtn().click();
    }
    public boolean hasError(){ return error().isVisible(); }
}
