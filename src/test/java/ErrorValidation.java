
import PageObject.CartPage;
import PageObject.ProductCatalogue;
import TestComponent.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.List;


public class ErrorValidation extends BaseTest {

   @Test(groups={"ErrorHandling"},retryAnalyzer = Retry.class)
   public void LoginErrorValidation() throws InterruptedException, IOException {
        //Wrong email id and password
       Thread.sleep(2000);
       landingPage.loginApplication("anshika@gmail.com", "Iamki000");
       //Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMessage());

       //For Fail
       Assert.assertEquals("Incorrect email or passwor.", landingPage.getErrorMessage());

   }

    @Test(groups={"ErrorHandling"})
    public void ProductErrorValidation() throws IOException, InterruptedException
    {

        String productName = "ZARA COAT 3";
        Thread.sleep(2000);
        ProductCatalogue productCatalague = landingPage.loginApplication("karthikeyarao@automation.com","Test@1234");

        Thread.sleep(5000);

        List<WebElement> products = productCatalague.getProductList();

        productCatalague.addProductToCart(productName);

        productCatalague.goToCartPage();

        CartPage cartPage = new CartPage(driver);
        Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");

        // Assert.assertFalse(match);

        //For Fail
        Assert.assertTrue(match);

    }


}
