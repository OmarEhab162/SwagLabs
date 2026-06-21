import Reuse.*;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.LoginPage;
import org.example.ProductsPage;
import org.testng.annotations.Test;
import java.util.ArrayList;


public class LoginTest extends BaseTest {
    private Logger log = LogManager.getLogger(LoginTest.class);
    @Severity(SeverityLevel.CRITICAL)
    @Description("this test case is to verify the login functionality with valid credentials")
    @Test
    public void ValidLogin()  {
        log.info("Starting test case is to verify the login functionality with valid credentials");
        log.info("open site on url : {}",configManager.getValue("url"));
        log.debug("site opened");
        log.info("check if the user name is displayed");
        softAssert.assertTrue(SwagLabsObjects.loginPage.getUserName().isDisplayed(),"user Name isn't displayed");
        log.debug("the user name is displayed");
        log.info("check if the user name is enabled");
        //loginPage.enterUserName(csvFileManager.getColumnsWithData().get("username").get(0));
        SwagLabsObjects.loginPage.enterUserName(configManager.getValue("username"));
        //loginPage.enterUserName(excelFileManager.getColumnData().get("UserName").get(0));
        log.debug("the user name is enabled");
        log.info("check if the password is displayed");
        softAssert.assertTrue(SwagLabsObjects.loginPage.getPassword().isDisplayed(),"Password isn't displayed");
        log.debug("the password is displayed");
        log.info("check the password is enabled");
        SwagLabsObjects.loginPage.enterPassword(configManager.getValue("password"));
        //loginPage.enterPassword(excelFileManager.getColumnData().get("Password").get(0));
        //loginPage.enterUserName(csvFileManager.getColumnsWithData().get("password").get(1));
        log.debug("the password is enabled");
        log.info("check if the login button is displayed");
        softAssert.assertTrue(SwagLabsObjects.loginPage.getLogin().isDisplayed(),"Login button isn't displayed");
        log.debug("the login button is displayed");
        SwagLabsObjects.products = SwagLabsObjects.loginPage.clickOnLoginButton();
        log.info("check if the login button redirect to products page");
        softAssert.assertEquals(SwagLabsObjects.products.getTitle().getText(),"Products");
        log.debug("the login button redirect to products page successfully");
        softAssert.assertAll();
    }
    @Severity(SeverityLevel.CRITICAL)
    @Description("this test case is to verify the login functionality with multiple invalid credentials")
    @Test
    public void InvalidLogin() {

        DriverSingleton.getDriverSingleton().getDriver().get(configManager.getValue("url"));
        LoginPage loginPage = new LoginPage(DriverSingleton.getDriverSingleton().getDriver());
        ArrayList<String> userData =(ArrayList<String>) jsonFileManagerInvalidLogin.getValue("username");
        ArrayList<String> passData =(ArrayList<String>) jsonFileManagerInvalidLogin.getValue("password");
        int j = 0;
        for(int i = 0;i<Math.max(userData.size(),passData.size());i++)
        {
            softAssert.assertTrue(loginPage.getUserName().isDisplayed(),"user Name isn't displayed");
            loginPage.enterUserName(userData.get(i));
            softAssert.assertTrue(loginPage.getPassword().isDisplayed(),"Password isn't displayed");
            loginPage.enterPassword(userData.get(i));
            if(passData.size()>=i)
            {
                loginPage.enterPassword(passData.get(i));
            }
            else
            {
                loginPage.enterPassword(passData.get(j));
                j++;
            }
            softAssert.assertTrue(loginPage.getLogin().isDisplayed(),"Login button isn't displayed");
            loginPage.clickOnLoginButton();
        }
        softAssert.assertAll();

    }

}
