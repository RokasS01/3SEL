package fr.kevin.moment_jeux.correction.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class GamePage extends AuthenticatedPage {

    private final By name = By.cssSelector("div.row h1");
    private final By releaseDate = By.xpath("//p[starts-with(normalize-space(), 'Sortie le')]");
    private final By publisher = By.xpath("//p[starts-with(normalize-space(), 'Editeur')]/a");
    private final By genre = By.xpath("//p[starts-with(normalize-space(), 'Genre')]/a");
    private final By platforms = By.cssSelector("ul.list-unstyled li a");
    private final By openReviewFormButton = By.cssSelector("button[title='Ajouter un commentaire']");
    private final By reviewForm = By.cssSelector("[data-hide-show-container='formReview']");
    private final By reviewDescription = By.cssSelector("#reviewDto #description");
    private final By reviewRating = By.cssSelector("#reviewDto #rating");
    private final By reviewSubmit = By.cssSelector("#reviewDto button[type='submit']");
    private final By reviewFormErrors = By.cssSelector("#reviewDto .invalid-feedback");
    private final By reviewCards = By.cssSelector(".main-review-card");
    private final By reviewExcerpts = By.cssSelector(".main-review-card p.review-description:not(.user-text)");
    private final By reviewFullTexts = By.cssSelector(".main-review-card p.review-description.user-text");
    private final By image = By.cssSelector(".container-img img");
    private final By uploadImageLink = By.cssSelector("h1 a.link-green");
    private final By reviewModerations = By.cssSelector(".main-review-card figcaption");
    private final By paginationText = By.cssSelector("#game-reviews div.mt-auto.mb-2 > span");
    private final By nextReviewsPage = By.cssSelector("#game-reviews .pagination a.next");

    public GamePage(WebDriver driver) {
        super(driver);
    }

    @Step("Ouvrir la fiche du jeu \"{slug}\"")
    public GamePage open(String slug) {
        goTo(GAME_PATH + "/" + slug);
        return this;
    }

    public String getName() {
        return getText(name);
    }

    public String getPublisher() {
        return getText(publisher);
    }

    public String getGenre() {
        return getText(genre);
    }

    public String getReleaseDate() {
        return getText(releaseDate).replace("Sortie le :", "").trim();
    }

    public List<String> getPlatforms() {
        return getTexts(platforms);
    }

    @Step("Ouvrir le formulaire de commentaire")
    public GamePage openReviewForm() {
        click(openReviewFormButton);
        waitVisible(reviewForm);
        return this;
    }

    @Step("Publier un commentaire avec la note {rating}")
    public GamePage addReview(String description, String rating) {
        type(reviewDescription, description);
        type(reviewRating, rating);
        clickAndWaitReload(reviewSubmit);
        return this;
    }

    public boolean isReviewFormDisplayed() {
        return isDisplayed(reviewForm);
    }

    public List<String> getReviewFormErrors() {
        return getTexts(reviewFormErrors);
    }

    public String getFirstReviewExcerpt() {
        return getText(reviewExcerpts);
    }

    public boolean isFirstReviewFullTextDisplayed() {
        return isDisplayed(reviewFullTexts);
    }

    public GamePage expandFirstReview() {
        click(reviewExcerpts);
        return this;
    }

    public String getFirstReviewFullText() {
        return getText(reviewFullTexts);
    }

    public String getImageSrc() {
        return waitVisible(image).getDomAttribute("src");
    }

    @Step("Ouvrir la page d'ajout d'image")
    public UploadImagePage openUploadImage() {
        clickAndWaitReload(uploadImageLink);
        return new UploadImagePage(driver);
    }

    public int getReviewCount() {
        return driver.findElements(reviewCards).size();
    }

    public List<String> getReviewExcerpts() {
        return getTexts(reviewExcerpts);
    }

    public String getFirstReviewModeration() {
        return getText(reviewModerations);
    }

    public String getPaginationText() {
        return getText(paginationText);
    }

    public GamePage nextReviewsPage() {
        clickAndWaitReload(nextReviewsPage);
        return this;
    }

}
