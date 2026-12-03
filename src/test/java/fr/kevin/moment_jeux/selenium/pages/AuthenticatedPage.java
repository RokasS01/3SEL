package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public abstract class AuthenticatedPage extends BasePage {

    private final By loggedUser = By.cssSelector("a.logged-user");
    private final By logoutButton = By.xpath("//button[@title='Se déconnecter']");
    private final By breadcrumbItems = By.cssSelector("ol.breadcrumb li");
    private final By breadcrumbGames = By.xpath("//ol[@class='breadcrumb']//a[normalize-space()='Les jeux']");
    private final By breadcrumbHome = By.xpath("//ol[@class='breadcrumb']//a[normalize-space()='Accueil']");

    public AuthenticatedPage(WebDriver driver) {
        super(driver);
    }

    public String getLoggedUserName() {
        return getText(loggedUser);
    }

    public LoginPage logout() {
        clickAndWaitReload(logoutButton);
        return new LoginPage(driver);
    }

    public ProfilePage openProfile() {
        clickAndWaitReload(loggedUser);
        return new ProfilePage(driver);
    }

    public SearchBar getSearchBar() {
        return new SearchBar(driver);
    }

    public Footer getFooter() {
        return new Footer(driver);
    }

    public List<String> getBreadcrumb() {
        waitVisible(breadcrumbItems);
        return getTexts(breadcrumbItems);
    }

    public GameListPage goToGames() {
        clickAndWaitReload(breadcrumbGames);
        return new GameListPage(driver);
    }

    public HomePage goToHome() {
        clickAndWaitReload(breadcrumbHome);
        return new HomePage(driver);
    }

}
