import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.example.CartPage;
import org.example.LoginPage;
import org.example.ProductDetails;
import org.example.ProductsPage;
import org.testng.annotations.Test;

public class ProductDetailsTest extends BaseTest {
    @Test
    public void ProductDetails() {
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(DriverSingleton.getDriverSingleton().getDriver());

        softAssert.assertTrue(loginPage.getUserName().isDisplayed(),"user Name isn't displayed");
        loginPage.enterUserName("standard_user");
        softAssert.assertTrue(loginPage.getPassword().isDisplayed(),"Password isn't displayed");
        loginPage.enterPassword("secret_sauce");
        softAssert.assertTrue(loginPage.getLogin().isDisplayed(),"Login button isn't displayed");

        ProductsPage products = loginPage.clickOnLoginButton();
        softAssert.assertTrue(products.getName().isDisplayed(),"The name of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(products.getDescription().isDisplayed(),"The description of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(products.getPrice().isDisplayed(),"The price of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(products.getAddToCart().isDisplayed(),"The add to cart button of product <Sauce Labs Backpack> isn't displayed");

        ProductDetails productDetails = products.clickOnProductName();
        softAssert.assertTrue(productDetails.getNameDet().isDisplayed(),"The name of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(productDetails.getDescDet().isDisplayed(),"The description of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(productDetails.getPriceDet().isDisplayed(),"The price of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(productDetails.getAddToCart().isDisplayed(),"The add to cart button of product <Sauce Labs Backpack> isn't displayed");
        softAssert.assertTrue(productDetails.getCartButton().isDisplayed(),"The cart button of product <Sauce Labs Backpack> isn't displayed ");

        productDetails.clickOnAddToCartButton();
        CartPage cart = productDetails.clickOnCartButton();
        softAssert.assertEquals(cart.getCartPageTitle().getText(),"Your Cart");
        softAssert.assertAll();
    }
}
