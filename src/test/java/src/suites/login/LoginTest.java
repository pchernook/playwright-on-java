package src.suites.login;
import src.fixtures.SuiteHooks;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import src.providers.CsvUsersProvider;

@Epic("E2E UI") @Feature("Authentication") @Story("Login")
public class LoginTest extends SuiteHooks {

    @Test(dataProvider = "userCreds", dataProviderClass = CsvUsersProvider.class)
    public void userCanLogin(String user, String pass){
        loginPage()
            .signIn(user, pass);
        Assert.assertTrue(inventoryPage().isVisible(), "Inventory grid must be visible");
    }

    @Test
      public void invalidUserSeesError(){
        loginPage().signIn("locked_out_user", "wrong");
        Assert.assertTrue(loginPage().hasError(), "Error banner should be visible");
      }

    @Test
    public void menuOpens(){
        loginPage().signIn("standard_user","secret_sauce");
        page.click("#react-burger-menu-btn");
        Assert.assertTrue(page.locator("#logout_sidebar_link").isVisible(), "Logout link visible");
    }
}
