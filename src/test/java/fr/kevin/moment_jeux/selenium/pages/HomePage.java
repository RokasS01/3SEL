package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class HomePage extends AuthenticatedPage {

    private final By reviewCards = By.cssSelector(".main-review-card");
    private final By moderationFilter = By.cssSelector("select.sortable-select");
    private final By acceptButtons = By.cssSelector("a[title='Accepter']");
    private final By refuseButtons = By.cssSelector("a[title='Refuser']");
    private final By exportLink = By.partialLinkText("Télécharger export Excel");
    private final By sortByRatingAsc = By.cssSelector("a[data-my-sortable='sort=rating,asc']");
    private final By sortByRatingDesc = By.cssSelector("a[data-my-sortable='sort=rating,desc']");
    private final By reviewRatings = By.cssSelector(".main-review-card .review-card .d-flex > p");
    private final By reviewModerations = By.cssSelector(".main-review-card figcaption");
    private final By reviewExcerpts = By.cssSelector(".main-review-card p.review-description:not(.user-text)");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        goTo(HOME_PATH);
        return this;
    }

    public HomePage filterReviews(String option) {
        selectByTextAndWaitReload(moderationFilter, option);
        return this;
    }

    public int getReviewCount() {
        return driver.findElements(reviewCards).size();
    }

    public HomePage refuseFirstReview() {
        click(refuseButtons);
        return this;
    }

    public HomePage acceptFirstReview() {
        clickAndWaitReload(acceptButtons);
        return this;
    }

    public boolean isModerationFilterPresent() {
        return isPresent(moderationFilter);
    }

    public boolean isExportLinkPresent() {
        return isPresent(exportLink);
    }

    public HomePage sortByRatingAsc() {
        clickAndWaitReload(sortByRatingAsc);
        return this;
    }

    public HomePage sortByRatingDesc() {
        clickAndWaitReload(sortByRatingDesc);
        return this;
    }

    public List<Double> getReviewRatings() {
        return getTexts(reviewRatings).stream()
                .map(rating -> Double.parseDouble(rating.replace("/ 20", "").trim()))
                .toList();
    }

    public List<String> getReviewModerations() {
        return getTexts(reviewModerations);
    }

    public String getFirstReviewModeration() {
        return getText(reviewModerations);
    }

    public String getFirstReviewExcerpt() {
        return getText(reviewExcerpts);
    }

}
