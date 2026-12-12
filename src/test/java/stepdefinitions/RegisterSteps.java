package stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import pages.RegisterPage;

import java.io.File;
import java.util.Map;
/** Example steps. Each step just calls a page object. */
public class RegisterSteps {

    private final RegisterPage registerPage = new RegisterPage();

    @When("I register with firstname {string} and lastname {string}")
    public void iLogInWith(String firstname, String lastname)
    {
        registerPage.enterName(firstname, lastname);
    }
    @When("I enter my email address {string} and mobile number {string}")
    public void iEnterEmailMobileNumber(String email,String mobile) {
       registerPage.enterEmail(email);
        registerPage.enterMobileNumber(mobile);
    }
    @When("I enter my gender as {string}")
    public void iSelect(String gender)
    {
       registerPage.selectGender(gender);
    }

    @When("I set my date of birth {string}")
    public void iSetDateOfBirth(String dob) {
        registerPage.setDateOfBirth(dob);
    }

    @When("I enter subject {string}")
    public void iEnterSubject(String subject) {
        registerPage.enterSubject(subject);
    }

    @When("I select hobby {string}")
    public void iSelectHobby(String hobby) {
        registerPage.selectHobby(hobby);
    }

    @When("I upload picture {string}")
    public void iUploadPicture(String path) {
        // Selenium needs an absolute path
      //  registerPage.uploadPicture(new File(path).getAbsolutePath());
    }

    @When("I enter current address {string}")
    public void iEnterCurrentAddress(String address) {
        registerPage.enterCurrentAddress(address);
    }

    @When("I select state {string} and city {string}")
    public void iSelectStateAndCity(String state, String city) {
        registerPage.selectState(state);
        registerPage.selectCity(city);
    }

    @When("I submit the registration form")
    public void iSubmitTheRegistrationForm() {
        registerPage.clickSubmit();
    }


    // ---------- Verifications ----------

    @Then("the registration should be successful")
    public void theRegistrationShouldBeSuccessful() {
        Assert.assertTrue(registerPage.isSubmissionSuccessful(), "Confirmation modal was not displayed");
    }
    @Then("the registration should not be successful")
    public void theRegistrationShouldNotBeSuccessful() {
        Assert.assertTrue(registerPage.isConfirmationModalHidden(), "Confirmation modal is still visible");
    }

    @Then("the confirmation title should be {string}")
    public void theConfirmationTitleShouldBe(String expected) {
        Assert.assertEquals(registerPage.getSubmissionSuccessTitle(), expected);
    }
    @Then("the confirmation modal should show:")
    public void theConfirmationModalShouldShow(DataTable table) {
        Assert.assertTrue(registerPage.isSubmissionSuccessful(), "Confirmation modal is not visible");

        SoftAssert soft = new SoftAssert();
        for (Map.Entry<String, String> row : table.asMap(String.class, String.class).entrySet()) {
            soft.assertEquals(registerPage.getSubmittedValue(row.getKey()), row.getValue(),
                    "Modal value for \"" + row.getKey() + "\"");
        }
        soft.assertAll();
    }
}
