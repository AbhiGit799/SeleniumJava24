import PageObject.*;
import TestComponent.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrder1 extends BaseTest {



   @Test(dataProvider = "getData",groups = {"Purchase"})
   public void submitOrder(HashMap<Object,Object> input) throws InterruptedException, IOException {

        Thread.sleep(5000);

        ProductCatalogue productCatalague = landingPage.loginApplication((String) input.get("email"), (String) input.get("password"));

        Thread.sleep(5000);

        List<WebElement> products = productCatalague.getProductList();

        productCatalague.addProductToCart((String) input.get("product"));

        productCatalague.goToCartPage();

        CartPage cartPage = new CartPage(driver);
        Boolean match = cartPage.VerifyProductDisplay((String) input.get("product"));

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
     public void OrderHistoryTest(HashMap<Object,Object> input) throws InterruptedException {

         ProductCatalogue productCatalague = landingPage.loginApplication((String) input.get("email"), (String) input.get("password"));
         Thread.sleep(5000);
         OrderPage orderPage = productCatalague.goToOrdersPage();
         Boolean match = orderPage.VerifyOrderDisplay((String) input.get("product"));
         Assert.assertTrue(match);
     }

     @DataProvider
     public Object[][] getData()
     {
         HashMap<String,String> map = new HashMap<String,String>();
	     map.put("email", "ab12@yopmail.com");
         map.put("password", "Abc#1234");
	     map.put("product", "ZARA COAT 3");

	     HashMap<String,String> map1 = new HashMap<String,String>();
         map1.put("email", "karthikeyarao@automation.com");
	     map1.put("password", "Test@1234");
	     map1.put("product", "ADIDAS ORIGINAL");

         return new Object[][]  {{map}, {map1}};

     }

}
