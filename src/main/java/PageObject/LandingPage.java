package PageObject;

import AbstractComponents.AbstractComponent;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponent {

    WebDriver driver;

    public LandingPage(WebDriver driver) {
        super(driver);//sending from child to parent
        this.driver = driver;
        PageFactory.initElements(driver, this); //this refers the current class driver
    }


   //WebElement userEmail = driver.findElement(By.id("userEmail"));

    //PageFactory Pattern
    @FindBy(id="userEmail")
    WebElement userEmail1;

    @FindBy(id="userPassword")
    WebElement userPassword1;

    @FindBy(id="login")
    WebElement submit;

    @FindBy(css="[class*='flyInOut']")
    WebElement errorMessage;

    public ProductCatalogue loginApplication(String email, String password)
    {
        userEmail1.sendKeys(email);
        userPassword1.sendKeys(password);
        submit.click();
        ProductCatalogue productCatalogue = new ProductCatalogue(driver);
        return productCatalogue;
    }

    public void goTo(String appurl)
    {
        driver.get(appurl);
    }

    public String getErrorMessage()
    {
        waitForWebElementToAppear(errorMessage);
        return errorMessage.getText();
    }

}
