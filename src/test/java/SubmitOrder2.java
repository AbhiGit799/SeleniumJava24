import PageObject.*;
import TestComponent.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrder2 extends BaseTest {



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
    public Object[][] getData() throws IOException
    {
        List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"/data/PurchaseOrder.json");
        return new Object[][]  {{data.get(0)}, {data.get(1) } };
    }

}
