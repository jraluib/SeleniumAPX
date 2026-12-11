package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;

/**
 * Page Object for the demoqa home page (category cards, header logo, banner, footer).
 */
public class HomePage {

    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    private final WebDriver driver;
    private final WebDriverWait wait;

    // ---------- Static locators ----------
    private final By headerLogoLink = By.cssSelector("header a[href^='https://demoqa.com']");
    private final By headerLogoImage = By.cssSelector("header a img");
    private final By bannerLink = By.cssSelector(".home-banner a");
    private final By bannerImage = By.cssSelector(".home-banner img.banner-image");
    private final By categoryCards = By.cssSelector(".category-cards a[data-discover='true']");
    private final By categoryCardTitles = By.cssSelector(".category-cards .card-body h5");
    private final By footerText = By.cssSelector("footer span");

    // ---------- Category cards (href-based CSS: independent of layout and styling) ----------
    private final By elementsCard = By.cssSelector(".category-cards a[href='/elements']");
    public static By formsCard = By.cssSelector(".category-cards a[href='/forms']");
    private final By alertsFrameWindowsCard = By.cssSelector(".category-cards a[href='/alertsWindows']");
    private final By widgetsCard = By.cssSelector(".category-cards a[href='/widgets']");
    private final By interactionsCard = By.cssSelector(".category-cards a[href='/interaction']");
    private final By bookStoreCard = By.cssSelector(".category-cards a[href='/books']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
    }

    // ---------- Navigation / page state ----------
    public HomePage open(String baseUrl) {
        driver.get(baseUrl);
        waitUntilLoaded();
        return this;
    }

    public HomePage waitUntilLoaded() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(categoryCards));
        return this;
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // ---------- Header ----------
    public boolean isLogoDisplayed() {
        return waitForVisible(headerLogoImage).isDisplayed();
    }

    public void clickLogo() {
        click(headerLogoLink);
    }

    // ---------- Banner (opens the Selenium training page in a new tab) ----------
    public boolean isBannerDisplayed() {
        return waitForVisible(bannerImage).isDisplayed();
    }

    public String getBannerAltText() {
        return waitForVisible(bannerImage).getAttribute("alt");
    }

    public String getBannerLink() {
        return waitForVisible(bannerLink).getAttribute("href");
    }

    /** Clicks the banner and switches the driver to the newly opened tab. */
    public void clickBannerAndSwitchToNewTab() {
        String originalWindow = driver.getWindowHandle();
        click(bannerLink);
        wait.until(d -> d.getWindowHandles().size() > 1);
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                break;
            }
        }
    }

    // ---------- Category cards ----------
    public List<String> getCategoryTitles() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(categoryCardTitles));
        return driver.findElements(categoryCardTitles).stream()
                .map(element -> element.getText().trim())
                .toList();
    }

    public int getCategoryCount() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(categoryCards));
        return driver.findElements(categoryCards).size();
    }

    /** Clicks a card by its visible title, e.g. "Forms" or "Alerts, Frame & Windows". */
    public void clickCategoryByTitle(String title) {
        By card = By.xpath("//div[contains(@class,'category-cards')]//a[.//h5[normalize-space()="
                + toXPathLiteral(title) + "]]");
        click(card);
    }

    public boolean isCategoryDisplayed(String title) {
        By card = By.xpath("//div[contains(@class,'category-cards')]//a[.//h5[normalize-space()="
                + toXPathLiteral(title) + "]]");
        return waitForVisible(card).isDisplayed();
    }

    public String getCategoryLink(String title) {
        By card = By.xpath("//div[contains(@class,'category-cards')]//a[.//h5[normalize-space()="
                + toXPathLiteral(title) + "]]");
        return waitForVisible(card).getAttribute("href");
    }

    public void openElements() {
        click(elementsCard);
    }

    public void openForms() {
        click(formsCard);
    }

    public void openAlertsFrameAndWindows() {
        click(alertsFrameWindowsCard);
    }

    public void openWidgets() {
        click(widgetsCard);
    }

    public void openInteractions() {
        click(interactionsCard);
    }

    public void openBookStoreApplication() {
        click(bookStoreCard);
    }

    // ---------- Footer ----------
    public String getFooterText() {
        return waitForVisible(footerText).getText().trim();
    }

    // ---------- Navigation verification ----------
    public void waitForUrlToContain(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }

    // ---------- Interaction helpers ----------
    private WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /** Waits until clickable, scrolls to center, clicks; falls back to a JS click if the click is intercepted. */
    private void click(By locator) {
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        scrollIntoView(element);
        try {
            element.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            ((org.openqa.selenium.JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", element);
        }
    }

    private void scrollIntoView(WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    /** Builds a safe XPath string literal (handles titles containing quotes). */
    private String toXPathLiteral(String text) {
        if (!text.contains("'")) {
            return "'" + text + "'";
        }
        if (!text.contains("\"")) {
            return "\"" + text + "\"";
        }
        return "concat('" + text.replace("'", "',\"'\",'") + "')";
    }
}
