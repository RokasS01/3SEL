package fr.kevin.moment_jeux.selenium.pages;

import fr.kevin.moment_jeux.selenium.utils.TestConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public abstract class BasePage {

    protected static final String BASE_URL = System.getenv().getOrDefault(
            "BASE_URL",
            "http://localhost:" + TestConfig.get("server.port")
    );

    protected static final String HOME_PATH = "/";
    protected static final String LOGIN_PATH = "/login";
    protected static final String REGISTER_PATH = "/inscription";
    protected static final String GAME_PATH = "/jeu";
    protected static final String NEW_GAME_PATH = GAME_PATH + "/nouveau";

    private static final Duration flashMessageTimeout = Duration.ofSeconds(15);

    private final By flashMessage = By.cssSelector("div.alert");
    private final By html = By.tagName("html");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected void goTo(String path) {
        driver.get(BASE_URL + path);
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void waitInvisibility(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected void waitTitleIs(String title) {
        wait.until(ExpectedConditions.titleIs(title));
    }

    protected void waitStalenessOf(WebElement element) {
        wait.until(ExpectedConditions.stalenessOf(element));
    }

    protected void click(By locator) {
        waitClickable(locator).click();
    }

    protected void clickAndWaitReload(By locator) {
        WebElement currentPage = driver.findElement(html);
        click(locator);
        waitStalenessOf(currentPage);
    }

    protected void keyEnter(By locator) {
        waitClickable(locator).sendKeys(Keys.ENTER);
    }

    protected void keyEnterAndWaitReload(By locator) {
        WebElement currentPage = driver.findElement(html);
        keyEnter(locator);
        waitStalenessOf(currentPage);
    }

    protected void selectByText(By locator, String text) {
        new Select(waitVisible(locator)).selectByVisibleText(text);
    }

    protected void selectByTextAndWaitReload(By locator, String text) {
        WebElement currentPage = driver.findElement(html);
        selectByText(locator, text);
        waitStalenessOf(currentPage);
    }

    protected void deselectByText(By locator, String text) {
        new Select(waitVisible(locator)).deselectByVisibleText(text);
    }

    protected String getSelectedText(By locator) {
        return new Select(waitVisible(locator)).getFirstSelectedOption().getText();
    }

    protected List<String> getSelectedTexts(By locator) {
        return new Select(waitVisible(locator)).getAllSelectedOptions().stream().map(WebElement::getText).toList();
    }

    protected void type(By locator, String text) {
        WebElement field = waitVisible(locator);
        field.clear();
        field.sendKeys(text);
    }

    protected void typeDate(By locator, String date) {
        LocalDate value = LocalDate.parse(date, DateTimeFormatter.ofPattern("ddMMyyyy"));
        ((JavascriptExecutor) driver).executeScript(
            "arguments[0].value = arguments[1];", waitVisible(locator), value.toString());
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected boolean isDisplayed(By locator) {
        List<WebElement> elements = driver.findElements(locator);
        return !elements.isEmpty() && elements.getFirst().isDisplayed();
    }

    protected String getText(By locator) {
        return waitVisible(locator).getText();
    }

    protected List<String> getTexts(By locator) {
        return driver.findElements(locator).stream().map(WebElement::getText).toList();
    }

    protected void switchToNewTab() {
        String currentTab = driver.getWindowHandle();
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(currentTab)) {
                driver.switchTo().window(handle);
                return;
            }
        }
    }

    public void closeTab() {
        driver.close();
        driver.switchTo().window(driver.getWindowHandles().iterator().next());
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isExpectedUrl(String url) {
        try {
            return wait.until(ExpectedConditions.urlContains(url));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getFlashMessage() {
        return getText(flashMessage);
    }

    public boolean isFlashMessageGone() {
        try {
            return new WebDriverWait(driver, flashMessageTimeout)
                    .until(ExpectedConditions.invisibilityOfElementLocated(flashMessage));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getAlertText() {
        return wait.until(ExpectedConditions.alertIsPresent()).getText();
    }

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    public void dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
    }

    public void back() {
        driver.navigate().back();
    }

    public void forward() {
        driver.navigate().forward();
    }

}
