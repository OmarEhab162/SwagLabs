import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.example.*;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    @Test
    public void Cart(){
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

        ProductDetails  productDetails= products.clickOnProductName();
        softAssert.assertTrue(productDetails.getNameDet().isDisplayed(),"The name of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(productDetails.getDescDet().isDisplayed(),"The description of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(productDetails.getPriceDet().isDisplayed(),"The price of product <Sauce Labs Backpack> isn't displayed ");
        softAssert.assertTrue(productDetails.getAddToCart().isDisplayed(),"The add to cart button of product <Sauce Labs Backpack> isn't displayed");
        softAssert.assertTrue(productDetails.getCartButton().isDisplayed(),"The cart button of product <Sauce Labs Backpack> isn't displayed ");
        productDetails.clickOnAddToCartButton();

        CartPage cart = productDetails.clickOnCartButton();
        softAssert.assertTrue(cart.checkCartProduct(productDetails),"The cart contains a product that doesn't selected");
        softAssert.assertTrue(cart.getProductCartName().isDisplayed(),"The name of product <Sauce Labs Backpack> in cart page isn't displayed ");
        softAssert.assertTrue(cart.getProductCartDesc().isDisplayed(),"The description of product <Sauce Labs Backpack> in cart page isn't displayed ");
        softAssert.assertTrue(cart.getProductCartPrice().isDisplayed(),"The price of product <Sauce Labs Backpack> in cart page isn't displayed ");
        softAssert.assertTrue(cart.getProductCheckoutButton().isDisplayed(),"The checkout button in cart page isn't displayed");
        softAssert.assertTrue(cart.getProductCartButton().isDisplayed(),"The cart button in cart page isn't displayed ");
        softAssert.assertTrue(cart.getProductCartRemoveButton().isDisplayed(),"The remove button in cart page isn't displayed ");
        //softAssert.assertTrue(cart.getProductCartContinueButton().isDisplayed(),"The continue shopping button in cart page isn't displayed ");

        CheckoutInformationPage checkoutInformation= cart.ClickOnCheckoutButton();
        softAssert.assertEquals(checkoutInformation.getPageTitle().getText(),"Checkout: Your Information");
        softAssert.assertAll();
    }
}
