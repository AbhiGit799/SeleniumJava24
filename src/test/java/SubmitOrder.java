import PageObject.*;
import TestComponent.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.List;

public class SubmitOrder extends BaseTest {

   // String productName = "ZARA COAT 3";

   @Test(dataProvider = "getData",groups = {"Purchase"})
   public void submitOrder(String email,String password,String productName) throws InterruptedException, IOException {

        Thread.sleep(5000);

        ProductCatalogue productCatalague = landingPage.loginApplication(email,password);

        Thread.sleep(5000);

        List<WebElement> products = productCatalague.getProductList();

        productCatalague.addProductToCart(productName);

        productCatalague.goToCartPage();

        CartPage cartPage = new CartPage(driver);
        Boolean match = cartPage.VerifyProductDisplay(productName);

        //Validation can't go to Pageojbect files.
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.goToCheckout();
        checkoutPage.selectCountry("India");


        ConfirmationPage confirmationPage = checkoutPage.submitOrder();
        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));

    }


    // To verify ZARA COAT 3 is displaying in order page
    @Test(dependsOnMethods = {"submitOrder"},dataProvider = "getData",groups = {"OrderHistory"})
     public void OrderHistoryTest(String email,String pasword,String productName) throws InterruptedException {

         ProductCatalogue productCatalague = landingPage.loginApplication(email,pasword);
         Thread.sleep(5000);
         OrderPage orderPage = productCatalague.goToOrdersPage();
         Boolean match = orderPage.VerifyOrderDisplay(productName);
         Assert.assertTrue(match);
     }

     @DataProvider
     public Object[][] getData()
     {
         return new Object[][]  {{"ab12@yopmail.com","Abc#1234","ZARA COAT 3"}, {"karthikeyarao@automation.com","Test@1234","ADIDAS ORIGINAL"}};
     }

}
