package stepdefinitions;

import framework.ConfigReader;
import framework.DriverFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.HomePage;

import java.util.List;

/** Step definitions for the demoqa home page. Each step only calls the HomePage page object. */
public class HomeSteps {

    private HomePage homePage;

    /**
     * Created lazily because the browser is started by the @Before hook,
     * and HomePage needs a live driver.
     */
    private HomePage home() {
        if (homePage == null) {
            homePage = new HomePage(DriverFactory.getDriver());
        }
        return homePage;
    }

    // ---------- Navigation ----------

    @Given("I am on the demoqa home page")
    public void iAmOnTheHomePage() {
        home().open(ConfigReader.get("url"));
    }

    @Then("I should be navigated to a URL containing {string}")
    public void iShouldBeNavigatedToAUrlContaining(String fragment) {
        home().waitForUrlToContain(fragment);
        Assert.assertTrue(home().getCurrentUrl().contains(fragment),
                "Expected URL to contain '" + fragment + "' but was " + home().getCurrentUrl());
    }

    // ---------- Header ----------

    @Then("the site logo should be displayed")
    public void theSiteLogoShouldBeDisplayed() {
        Assert.assertTrue(home().isLogoDisplayed(), "Logo is not displayed");
    }

    @When("I click the site logo")
    public void iClickTheSiteLogo() {
        home().clickLogo();
    }

    // ---------- Banner ----------

    @Then("the training banner should be displayed")
    public void theTrainingBannerShouldBeDisplayed() {
        Assert.assertTrue(home().isBannerDisplayed(), "Banner is not displayed");
    }

    @Then("the banner alt text should be {string}")
    public void theBannerAltTextShouldBe(String expected) {
        Assert.assertEquals(home().getBannerAltText(), expected);
    }

    @Then("the banner should link to {string}")
    public void theBannerShouldLinkTo(String expected) {
        Assert.assertEquals(home().getBannerLink(), expected);
    }

    /** The banner opens in a new tab, so this step also switches the driver to it. */
    @When("I click the training banner")
    public void iClickTheTrainingBanner() {
        home().clickBannerAndSwitchToNewTab();
    }

    // ---------- Category cards ----------

    @Then("the home page should show {int} categories")
    public void theHomePageShouldShowCategories(int expected) {
        Assert.assertEquals(home().getCategoryCount(), expected);
    }

    @Then("the home page should list the categories:")
    public void theHomePageShouldListTheCategories(DataTable table) {
        List<String> expected = table.asList();
        Assert.assertEquals(home().getCategoryTitles(), expected, "Category titles (in order)");
    }

    @Then("the {string} category should be displayed")
    public void theCategoryShouldBeDisplayed(String title) {
        Assert.assertTrue(home().isCategoryDisplayed(title), title + " category is not displayed");
    }

    @Then("the {string} category should link to {string}")
    public void theCategoryShouldLinkTo(String title, String path) {
        // getAttribute("href") returns the absolute URL, so compare the ending
        String href = home().getCategoryLink(title);
        Assert.assertTrue(href.endsWith(path), "Expected " + title + " link to end with " + path + " but was " + href);
    }

    @When("I open the {string} category")
    public void iOpenTheCategory(String title) {
        home().clickCategoryByTitle(title);
    }

    // ---------- Footer ----------

    @Then("the footer should contain {string}")
    public void theFooterShouldContain(String text) {
        Assert.assertTrue(home().getFooterText().contains(text),
                "Footer text was: " + home().getFooterText());
    }
}
