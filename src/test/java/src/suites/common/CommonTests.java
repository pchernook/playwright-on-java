package src.suites.common;
import src.fixtures.SuiteHooks;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("E2E UI") @Feature("Common")
public class CommonTests extends SuiteHooks {

  @Test
  @Story("Headed flag")
  public void baseUrlLoads(){
    Assert.assertTrue(loginPage().title() != null, "Base URL loaded and title accessible");
  }

  @Test
  @Story("Title present")
  public void titlePresent(){
    Assert.assertTrue(loginPage().title().length() > 0, "Page title not empty");
  }
}
