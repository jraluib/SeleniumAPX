package stepdefinitions;

import framework.ConfigReader;
import framework.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.HomePage;

import static pages.HomePage.*;

/** Generic steps reusable in any feature file. */
public class CommonSteps {

    @Given("I open the application")
    public void iOpenTheApplication() {
        DriverFactory.getDriver().get(ConfigReader.get("url"));
    }
    @Given("I open the application and go to register page")
    public void iOpenTheApplicationRegister() {
        DriverFactory.getDriver().get(ConfigReader.get("url2"));
    }
    @Then("the page title should contain {string}")
    public void thePageTitleShouldContain(String text) {
        Assert.assertTrue(DriverFactory.getDriver().getTitle().contains(text));
    }
}
