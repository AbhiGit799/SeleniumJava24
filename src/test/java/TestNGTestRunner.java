
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
//cucumber->  TestNG, junit

@CucumberOptions(
        //features="src/test/cucumber/SubmitOrder.feature",
        features="src/test/cucumber",
        glue="stepDefinitions",
        monochrome=true,
        //tags = "@Regression",
        tags="@ErrorValidation",
        plugin= {"html:target/cucumber.html"})

public class TestNGTestRunner extends AbstractTestNGCucumberTests{


}
