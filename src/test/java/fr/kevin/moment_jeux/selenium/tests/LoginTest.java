package fr.kevin.moment_jeux.selenium.tests;

import fr.kevin.moment_jeux.selenium.pages.GameListPage;
import fr.kevin.moment_jeux.selenium.pages.LoginPage;
import fr.kevin.moment_jeux.selenium.pages.RegisterPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Connexion")
@Severity(SeverityLevel.BLOCKER)
public class LoginTest extends BaseTest {

    @Test // 1.2
    @Story("Un visiteur accède à la page de connexion")
    @Description("La page de connexion s'affiche avec le titre \"Se connecter\".")
    @Severity(SeverityLevel.MINOR)
    public void testLoginPageIsDisplayed() {
        String title = new LoginPage(driver)
                .open()
                .getPageTitle();

        assertEquals("Se connecter", title);
    }

    @Test // 1.3
    @Story("Un visiteur non connecté n'a pas accès au site")
    @Description("Ouvrir la liste des jeux sans être connecté redirige vers la page de connexion")
    public void testGamesPageRedirectsToLogin() {
        new GameListPage(driver).open();

        assertTrue(new LoginPage(driver).isDisplayed());
    }

    @Test // 1.4
    @Story("Un visiteur accède à la page de connexion")
    @Description("Les boutons précédent et suivant du navigateur passent de la connexion à l'inscription")
    @Severity(SeverityLevel.TRIVIAL)
    public void testNavigateBackToLogin() {
        new LoginPage(driver).open();
        RegisterPage rp = new RegisterPage(driver).open();

        rp.back();
        assertTrue(rp.isExpectedUrl("login"));

        rp.forward();
        assertTrue(rp.isExpectedUrl("inscription"));
    }

    @Test
    @Story("Un visiteur accède à la page de connexion")
    @Description("Le formulaire contient le champ pseudo, un champ mot de passe masqué, le titre et le lien d'inscription")
    @Severity(SeverityLevel.TRIVIAL)
    void testLoginFormElements() {
        LoginPage loginPage = new LoginPage(driver)
                .open();

        assertEquals("Pseudo ou email", loginPage.getUsernamePlaceholder());
        assertEquals("password", loginPage.getPasswordFieldType());
        assertTrue(loginPage.getHeading().contains("Se connecter"));
        assertTrue(loginPage.hasRegisterLink());
    }

    @Test // 3.2
    @Story("Un utilisateur se connecte avec son compte")
    @Description("Un joueur se connecte avec son pseudo : il arrive sur l'accueil, son pseudo affiché en haut à droite")
    public void testLoginAsGamer() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("jacklynhyde", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("jacklynhyde"));
    }

    @Test // 3.3
    @Story("Un utilisateur se connecte avec son compte")
    @Description("Un modérateur se connecte avec son email, en validant avec la touche Entrée")
    public void testLoginWithEmail() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("admin"));
    }

    @Test // 3.4
    @Story("Un utilisateur se trompe de mot de passe")
    @Description("Un mauvais mot de passe laisse l'utilisateur sur la page de connexion, avec un message d'erreur")
    public void testLoginWithWrongPassword() {
        LoginPage lp = new LoginPage(driver)
                .open();

        lp.loginExpectingError("admin", "12345");

        assertTrue(lp.isExpectedUrl("error"));
        assertTrue(lp.getErrorMessage().contains("Identifiants sont incorrects !"));
    }

    @Test // 3.6
    @Story("Un utilisateur se déconnecte")
    @Description("Après la déconnexion, l'utilisateur revient sur la page de connexion")
    public void testLogout() {
        LoginPage lp = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .logout();

        assertTrue(lp.isDisplayed());
    }

}
