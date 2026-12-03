package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class NewGamePage extends AuthenticatedPage {

    private final By name = By.id("name");
    private final By releaseDate = By.id("publishedAt");
    private final By description = By.id("description");
    private final By genre = By.id("genre");
    private final By classification = By.id("classification");
    private final By businessModel = By.id("businessModel");
    private final By publisher = By.id("publisher");
    private final By platforms = By.id("platforms");
    private final By platformsSummary = By.cssSelector("[data-multiple-select-input='platforms']");
    private final By submitButton = By.cssSelector("#gameDto button[type='submit']");
    private final By errorMessages = By.cssSelector("#gameDto .invalid-feedback");
    private final By body = By.tagName("body");

    public NewGamePage(WebDriver driver) {
        super(driver);
    }

    public NewGamePage open() {
        goTo(NEW_GAME_PATH);
        return this;
    }

    public NewGamePage setName(String name) {
        type(this.name, name);
        return this;
    }

    public NewGamePage setReleaseDate(String date) {
        typeDate(releaseDate, date);
        return this;
    }

    public NewGamePage setDescription(String description) {
        type(this.description, description);
        return this;
    }

    public NewGamePage selectGenre(String genre) {
        selectByText(this.genre, genre);
        return this;
    }

    public NewGamePage selectClassification(String classification) {
        selectByText(this.classification, classification);
        return this;
    }

    public NewGamePage selectBusinessModel(String model) {
        selectByText(businessModel, model);
        return this;
    }

    public NewGamePage selectPublisher(String publisher) {
        selectByText(this.publisher, publisher);
        return this;
    }

    public NewGamePage selectPlatforms(String... platforms) {
        for (String platform : platforms) {
            selectByText(this.platforms, platform);
        }
        return this;
    }

    public NewGamePage deselectPlatform(String platform) {
        deselectByText(platforms, platform);
        return this;
    }

    public String getSelectedGenre() {
        return getSelectedText(genre);
    }

    public String getSelectedClassification() {
        return getSelectedText(classification);
    }

    public String getSelectedPublisher() {
        return getSelectedText(publisher);
    }

    public List<String> getSelectedPlatforms() {
        return getSelectedTexts(platforms);
    }

    public String getPlatformsSummary() {
        return waitVisible(platformsSummary).getDomProperty("value");
    }

    public GamePage submit() {
        clickAndWaitReload(submitButton);
        return new GamePage(driver);
    }

    public NewGamePage submitExpectingErrors() {
        clickAndWaitReload(submitButton);
        return this;
    }

    public List<String> getErrorMessages() {
        return getTexts(errorMessages);
    }

    public boolean isAccessDenied() {
        return !isPresent(name) && getText(body).contains("403");
    }

}
