import Reuse.BaseTest;
import Reuse.DriverSingleton;
import org.example.*;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class CheckoutInformationTest extends BaseTest {
    @Test
    public void CheckoutInformation(){
        DriverSingleton.getDriverSingleton().getDriver().get("https://www.saucedemo.com");
        LoginPage loginPage = new LoginPage(DriverSingleton.getDriverSingleton().getDriver());

        softAssert.assertTrue(loginPage.getUserName().isDisplayed(),"user Name isn't displayed");
        loginPage.enterUserName(configManager.getValue("username"));
        softAssert.assertTrue(loginPage.getPassword().isDisplayed(),"Password isn't displayed");
        loginPage.enterPassword(configManager.getValue("password"));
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

        CheckoutInformationPage checkoutInfo= cart.ClickOnCheckoutButton();

        softAssert.assertEquals(checkoutInfo.getPageTitle().getText(),"Checkout: Your Information");
        ArrayList<String> firstNameData =jsonFileManagerCheckoutInformation.getArrayList("firstname");
        ArrayList<String> lastNameData =jsonFileManagerCheckoutInformation.getArrayList("lastname");
        ArrayList<String> postalCodeData =jsonFileManagerCheckoutInformation.getArrayList("postalcode");
        for(int i = 0;i<Math.max(firstNameData.size(), lastNameData.size());i++)
        {
            softAssert.assertTrue(checkoutInfo.getFirstName().isDisplayed(),"The first name field in checkout information page isn't displayed");
            checkoutInfo.enterFirstName(firstNameData.get(i));
            softAssert.assertTrue(checkoutInfo.getLastName().isDisplayed(),"The last name field in checkout information page isn't displayed");
            checkoutInfo.enterLastName(lastNameData.get(i));
            softAssert.assertTrue(checkoutInfo.getPostalCode().isDisplayed(),"The postal code field in checkout information page isn't displayed");
            checkoutInfo.enterPostalCode(postalCodeData.get(i));
            softAssert.assertTrue(checkoutInfo.getContinueButton().isDisplayed(),"The continue button in checkout information page isn't displayed");
            softAssert.assertTrue(checkoutInfo.getCancelButton().isDisplayed(),"The cancel button in checkout information page isn't displayed ");
            softAssert.assertTrue(checkoutInfo.getCartButton().isDisplayed(),"The cart button in checkout information page isn't displayed ");
            CheckoutOverviewPage checkoutOverview = checkoutInfo.ClickOnContinueButton();
            softAssert.assertEquals(checkoutOverview.getPageTitle().getText(),"Checkout: Overview");
        }
        softAssert.assertAll();
    }
}
