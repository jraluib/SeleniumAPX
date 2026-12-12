package pages;

import framework.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;


/** Example page object. Replace the locators with the ones from your own app. */
public class RegisterPage extends BasePage {

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");
    // Text Fields
    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By emailInput = By.id("userEmail");
    private final By mobileInput = By.id("userNumber");
    private final By dateOfBirthInput = By.id("dateOfBirthInput");
    private final By subjectsInput = By.id("subjectsInput");
    private final By currentAddressInput = By.id("currentAddress");






    // Gender Radio Buttons
    private final By maleRadio = By.cssSelector("label[for='gender-radio-1']");
    private final By femaleRadio = By.cssSelector("label[for='gender-radio-2']");
    private final By otherRadio = By.cssSelector("label[for='gender-radio-3']");

    // Hobbies Checkboxes
    private final By sportsCheckbox = By.cssSelector("label[for='hobbies-checkbox-1']");
    private final By readingCheckbox = By.cssSelector("label[for='hobbies-checkbox-2']");
    private final By musicCheckbox = By.cssSelector("label[for='hobbies-checkbox-3']");

    // File Upload
    private final By uploadPictureInput = By.id("uploadPicture");

    // State & City
    private final By stateDropdown = By.id("state");
    private final By stateInput = By.id("react-select-3-input");

    private final By cityDropdown = By.id("city");
    private final By cityInput = By.id("react-select-4-input");

    // Submit
    private final By submitButton = By.id("submit");

    // Success Modal
    private final By successModal = By.className("modal-content");
    private final By successModalTitle = By.id("example-modal-sizes-title-lg");



    private WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }



    /** demoqa has ads/footers that often cover elements, so click through JavaScript. */
    private void jsClick(By locator) {
        WebElement el = waitForClickable(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
    }

    public void enterName(String firstName, String lastName) {

        type(firstNameInput, firstName);
        type(lastNameInput, lastName);

    }

    public void enterLastName(String lastName) {
        WebElement element = waitForVisibility(lastNameInput);
        element.clear();
        element.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        WebElement element = waitForVisibility(emailInput);
        element.clear();
        element.sendKeys(email);
    }

    public void enterMobileNumber(String mobileNumber) {
        WebElement element = waitForVisibility(mobileInput);
        element.clear();
        element.sendKeys(mobileNumber);
    }

    public void selectGender(String gender) {
        gender = gender.toLowerCase();
        if (gender.equals("male")) {
            waitForClickable(maleRadio).click();
        }else if (gender.equals("female")){
            waitForClickable(femaleRadio).click();
        }
        else{
            waitForClickable(otherRadio).click();
        }
    }


    /** Date format on the page is "dd MMM yyyy", e.g. "15 Mar 1995". */
    public void setDateOfBirth(String date) {
        WebElement element = waitForVisibility(dateOfBirthInput);
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(date);
        element.sendKeys(Keys.ENTER);
    }

    public void enterSubject(String subject) {
        WebElement element = waitForVisibility(subjectsInput);
        element.sendKeys(subject);
        element.sendKeys(Keys.ENTER);
    }

    public void selectHobby(String hobby) {
        switch (hobby.toLowerCase()) {
            case "sports" -> jsClick(sportsCheckbox);
            case "reading" -> jsClick(readingCheckbox);
            case "music" -> jsClick(musicCheckbox);
            default -> throw new IllegalArgumentException("Unknown hobby: " + hobby);
        }
    }

    public void uploadPicture(String absoluteFilePath) {
        // file inputs are often hidden, so only presence is required
        wait.until(ExpectedConditions.presenceOfElementLocated(uploadPictureInput)).sendKeys(absoluteFilePath);
    }

    public void enterCurrentAddress(String address) {
        type(currentAddressInput, address);
    }

    public void selectState(String state) {
        jsClick(stateDropdown);
        WebElement input = waitForVisibility(stateInput);
        input.sendKeys(state);
        input.sendKeys(Keys.ENTER);
    }

    public void selectCity(String city) {
        jsClick(cityDropdown);
        WebElement input = waitForVisibility(cityInput);
        input.sendKeys(city);
        input.sendKeys(Keys.ENTER);
    }

    public void clickSubmit() {
        jsClick(submitButton);
    }

    // ---------- verifications ----------
    public String getSubmissionSuccessTitle() {
        return waitForVisibility(successModalTitle).getText();
    }
    /** Waits until the confirmation modal is gone (closed or removed from the page). */
    public boolean isConfirmationModalHidden() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(successModal));
    }
    public boolean isSubmissionSuccessful() {
        return waitForVisibility(successModal).isDisplayed();
    }

    /** Value shown in the confirmation modal for a row label, e.g. "Student Name" -> "John Smith". */
    public String getSubmittedValue(String label) {
        By value = By.xpath("//div[contains(@class,'modal-body')]//tr[td[1][normalize-space()='" + label + "']]/td[2]");
        return waitForVisibility(value).getText().trim();
    }
}
