package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchBar extends BasePage {

    private static final Duration absenceTimeout = Duration.ofSeconds(1);

    private final By input = By.cssSelector("[data-search-bar-games]");
    private final By resultList = By.cssSelector(".search-results");
    private final By resultNames = By.cssSelector(".search-result-name");
    private final By resultGenres = By.cssSelector(".search-result-genre");
    private final By noResult = By.cssSelector(".search-no-result");

    public SearchBar(WebDriver driver) {
        super(driver);
    }

    public SearchBar search(String text) {
        List<WebElement> previousList = driver.findElements(resultList);
        waitVisible(input).sendKeys(Keys.chord(Keys.CONTROL, "a"), text);
        if (!previousList.isEmpty()) {
            waitStalenessOf(previousList.getFirst());
        }
        return this;
    }

    public List<String> getResultNames() {
        waitVisible(resultList);
        return getTexts(resultNames);
    }

    public List<String> getResultGenres() {
        waitVisible(resultList);
        return getTexts(resultGenres);
    }

    public boolean isNoResultDisplayed() {
        try {
            return waitVisible(noResult).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isResultListDisplayed() {
        try {
            new WebDriverWait(driver, absenceTimeout).until(ExpectedConditions.visibilityOfElementLocated(resultList));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public SearchBar close() {
        waitVisible(input).sendKeys(Keys.ESCAPE);
        waitInvisibility(resultList);
        return this;
    }

    public String getInputValue() {
        return waitVisible(input).getDomProperty("value");
    }

    public GamePage openResult(String name) {
        waitVisible(resultList);
        click(By.xpath("//a[contains(@class, 'search-result-link')][span[@class='search-result-name' and text()='" + name + "']]"));
        waitTitleIs(name);
        return new GamePage(driver);
    }

}
