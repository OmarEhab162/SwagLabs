import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.example.*;
import org.testng.annotations.Test;

public class CheckoutCompleteTest extends BaseTest {
    @Test
    public void CheckoutComplete(){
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

        CheckoutInformationPage checkoutInfo = cart.ClickOnCheckoutButton();

        softAssert.assertEquals(checkoutInfo.getPageTitle().getText(),"Checkout: Your Information");
        softAssert.assertTrue(checkoutInfo.getFirstName().isDisplayed(),"The first name field in checkout information page isn't displayed");
        softAssert.assertTrue(checkoutInfo.getLastName().isDisplayed(),"The last name field in checkout information page isn't displayed");
        softAssert.assertTrue(checkoutInfo.getPostalCode().isDisplayed(),"The postal code field in checkout information page isn't displayed");
        softAssert.assertTrue(checkoutInfo.getContinueButton().isDisplayed(),"The continue button in checkout information page isn't displayed");
        softAssert.assertTrue(checkoutInfo.getCancelButton().isDisplayed(),"The cancel button in checkout information page isn't displayed ");
        softAssert.assertTrue(checkoutInfo.getCartButton().isDisplayed(),"The cart button in checkout information page isn't displayed ");

        checkoutInfo.enterFirstName("Omar");
        checkoutInfo.enterLastName("Ehab");
        checkoutInfo.enterPostalCode("7824");

        CheckoutOverviewPage checkoutOverview = checkoutInfo.ClickOnContinueButton();

        softAssert.assertEquals(checkoutOverview.getPageTitle().getText(),"Checkout: Overview");
        softAssert.assertTrue(checkoutOverview.getProductName().isDisplayed(),"The name of product <Sauce Labs Backpack> in checkout overview page isn't displayed ");
        softAssert.assertTrue(checkoutOverview.getProductDescription().isDisplayed(),"The description of product <Sauce Labs Backpack> in checkout overview page isn't displayed");
        softAssert.assertTrue(checkoutOverview.getProductPrice().isDisplayed(),"The price of product <Sauce Labs Backpack> in checkout overview page isn't displayed");
        softAssert.assertTrue(checkoutOverview.getPaymentInfo().isDisplayed(),"The payment information in checkout overview page isn't displayed");
        softAssert.assertTrue(checkoutOverview.getShippingInfo().isDisplayed(),"The shipping information in checkout overview page isn't displayed ");
        softAssert.assertTrue(checkoutOverview.getTotalPriceWithoutTax().isDisplayed(),"The total price without taxes in checkout overview page isn't displayed ");
        softAssert.assertTrue(checkoutOverview.getTax().isDisplayed(),"The tax in checkout overview page isn't displayed ");
        softAssert.assertTrue(checkoutOverview.getTotalPriceWithTax().isDisplayed(),"The total price with taxes in checkout overview page isn't displayed ");
        softAssert.assertTrue(checkoutOverview.getFinishButton().isDisplayed(),"The finish button in checkout overview page isn't displayed");
        softAssert.assertTrue(checkoutOverview.getCancelButton().isDisplayed(),"The cancel button in checkout overview page isn't displayed ");
        softAssert.assertTrue(checkoutOverview.getCartButton().isDisplayed(),"The cart button in checkout overview page isn't displayed ");

        softAssert.assertTrue(checkoutOverview.CheckTotalPriceWithoutAddTax(checkoutOverview),"The total price without adding taxes in checkout overview page isn't correct ");
        softAssert.assertTrue(checkoutOverview.CheckTotalPriceWithAddTax(checkoutOverview),"The total price with adding taxes in checkout overview page isn't correct ");

        CheckoutCompletePage checkoutComplete = checkoutOverview.ClickOnFinishButton();

        softAssert.assertEquals(checkoutComplete.getPageTitle().getText(),"Checkout: Complete!");
        softAssert.assertEquals(checkoutComplete.getThankfulMessage().getText(),"Thank you for your order!");
        softAssert.assertEquals(checkoutComplete.getNoteMessage().getText(),"Your order has been dispatched, and will arrive just as fast as the pony can get there!");
        softAssert.assertTrue(checkoutComplete.getCartButton().isDisplayed(),"The cart button in checkout complete page isn't displayed");
        softAssert.assertTrue(checkoutComplete.getBackHomeButton().isDisplayed(),"The back home button in checkout complete page isn't displayed ");
        softAssert.assertTrue(checkoutComplete.getCartButton().isDisplayed(),"The cart button in checkout complete page isn't displayed ");
        softAssert.assertTrue(checkoutComplete.getMenuButton().isDisplayed(),"The menu button in checkout complete page isn't displayed ");

        softAssert.assertAll();
    }
}
