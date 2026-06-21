import Reuse.DriverSingleton;
import org.example.LoginPage;
import org.example.ProductDetails;
import org.example.ProductsPage;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Reuse.BaseTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductsTest extends BaseTest{
    @Test
    public void Products() {
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(DriverSingleton.getDriverSingleton().getDriver());

        softAssert.assertTrue(loginPage.getUserName().isDisplayed(),"user Name isn't displayed");
        loginPage.enterUserName("standard_user");
        softAssert.assertTrue(loginPage.getPassword().isDisplayed(),"Password isn't displayed");
        loginPage.enterPassword("secret_sauce");
        softAssert.assertTrue(loginPage.getLogin().isDisplayed(),"Login button isn't displayed");

        ProductsPage products = loginPage.clickOnLoginButton();
        softAssert.assertEquals(products.getTitle().getText(),"Products");
        softAssert.assertTrue(products.getName().isDisplayed(),"The name of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(products.getDescription().isDisplayed(),"The description of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(products.getPrice().isDisplayed(),"The price of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(products.getAddToCart().isDisplayed(),"The add to cart button of product <Sauce Labs Backpack> isn't displayed");
        softAssert.assertTrue(products.getCartButton().isDisplayed(),"The cart button of product <Sauce Labs Backpack> isn't displayed");

        ProductDetails productDetails = products.clickOnProductName();
        softAssert.assertTrue((productDetails.getNameDet().isDisplayed()) && (productDetails.getDescDet().isDisplayed()) && (productDetails.getPriceDet().isDisplayed() && (productDetails.getImgDet().isDisplayed())));
        softAssert.assertAll();
    }
}
