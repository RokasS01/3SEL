package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class GameListPage extends AuthenticatedPage {

    private final By gameNames = By.cssSelector(".main-game-card .game-card > div:nth-child(1) > p:nth-child(1)");
    private final By gameGenres = By.cssSelector(".main-game-card .game-card > div:nth-child(3) > p:nth-child(2)");
    private final By paginationText = By.cssSelector("div.mt-auto.mb-2 > span");
    private final By selectedGenre = By.cssSelector("h1 .selected-genre");
    private final By nextPage = By.cssSelector(".pagination a.next");
    private final By lastPage = By.cssSelector(".pagination a.last");
    private final By sortByNameAsc = By.cssSelector("a[data-my-sortable='sort=name,asc']");
    private final By resetFilters = By.cssSelector("a[title='Réinitialiser les filtres']");
    private final By addGameLink = By.cssSelector("a[title='Ajouter un jeu']");

    public GameListPage(WebDriver driver) {
        super(driver);
    }

    public GameListPage open() {
        goTo(GAME_PATH);
        return this;
    }

    public List<String> getGameNames() {
        waitVisible(gameNames);
        return getTexts(gameNames);
    }

    public List<String> getGameGenres() {
        waitVisible(gameGenres);
        return getTexts(gameGenres);
    }

    public String getPaginationText() {
        return getText(paginationText);
    }

    public String getSelectedGenre() {
        if (!isPresent(selectedGenre)) {
            return "";
        }
        return getText(selectedGenre).replaceFirst("^:", "").trim();
    }

    public GameListPage nextPage() {
        clickAndWaitReload(nextPage);
        return this;
    }

    public GameListPage lastPage() {
        clickAndWaitReload(lastPage);
        return this;
    }

    public boolean hasNextPage() {
        return isPresent(nextPage);
    }

    public boolean hasLastPage() {
        return isPresent(lastPage);
    }

    public GameListPage sortByNameAsc() {
        clickAndWaitReload(sortByNameAsc);
        return this;
    }

    public GameListPage resetFilters() {
        clickAndWaitReload(resetFilters);
        return this;
    }

    public GamePage openGame(String name) {
        click(By.xpath("//a[contains(@class, 'main-game-card')][.//p[normalize-space()='" + name + "']]"));
        waitTitleIs(name);
        return new GamePage(driver);
    }

    public NewGamePage openNewGameForm() {
        clickAndWaitReload(addGameLink);
        return new NewGamePage(driver);
    }

}
