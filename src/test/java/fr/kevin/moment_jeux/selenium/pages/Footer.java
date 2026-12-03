package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Footer extends BasePage {

    private final By footer = By.cssSelector("footer.site-footer");
    private final By mostReviewedLinks = By.cssSelector(".footer-most-reviewed li a");
    private final By bestReviewLinks = By.cssSelector(".footer-best-reviews li a");
    private final By topGenreLinks = By.cssSelector(".footer-top-genres li a");

    public Footer(WebDriver driver) {
        super(driver);
    }

    public Footer scrollTo() {
        new Actions(driver).scrollToElement(waitVisible(footer)).perform();
        return this;
    }

    public int getMostReviewedGamesCount() {
        return driver.findElements(mostReviewedLinks).size();
    }

    public String getMostReviewedGameName(int index) {
        return getTexts(mostReviewedLinks).get(index);
    }

    public GamePage openMostReviewedGame(int index) {
        openInNewTab(mostReviewedLinks, index);
        isExpectedUrl(GAME_PATH + "/");
        return new GamePage(driver);
    }

    public int getBestReviewsCount() {
        return driver.findElements(bestReviewLinks).size();
    }

    public String getBestReviewGameName(int index) {
        return getTexts(bestReviewLinks).get(index);
    }

    public GamePage openBestReview(int index) {
        openInNewTab(bestReviewLinks, index);
        isExpectedUrl("#game-reviews");
        return new GamePage(driver);
    }

    public int getTopGenresCount() {
        return driver.findElements(topGenreLinks).size();
    }

    public String getTopGenreName(int index) {
        return getTexts(topGenreLinks).get(index);
    }

    public GameListPage openTopGenre(int index) {
        openInNewTab(topGenreLinks, index);
        isExpectedUrl("genre=");
        return new GameListPage(driver);
    }

    private void openInNewTab(By links, int index) {
        WebElement link = driver.findElements(links).get(index);
        new Actions(driver).scrollToElement(link).perform();
        link.click();
        switchToNewTab();
    }

}
