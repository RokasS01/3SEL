package fr.kevin.moment_jeux.correction.tests;

import fr.kevin.moment_jeux.correction.pages.GameListPage;
import fr.kevin.moment_jeux.correction.pages.LoginPage;
import fr.kevin.moment_jeux.correction.pages.RegisterPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Connexion")
@Severity(SeverityLevel.NORMAL)
public class LoginTest extends BaseTest {

    @Test // 1.2
    @Story("Un visiteur ouvre la page de connexion")
    @Description("Vérifie que l'onglet de la page de connexion a pour titre « Se connecter »")
    @Severity(SeverityLevel.TRIVIAL)
    public void testLoginPageIsDisplayed() {
        String title = new LoginPage(driver)
                .open()
                .getPageTitle();

        assertEquals("Se connecter", title);
    }

    @Test // 1.3
    @Story("Un visiteur non connecté est renvoyé vers la page de connexion")
    @Description("Vérifie qu'en ouvrant la liste des jeux sans être connecté, on arrive sur la page de connexion")
    @Severity(SeverityLevel.CRITICAL)
    public void testGamesPageRedirectsToLogin() {
        new GameListPage(driver).open();

        assertTrue(new LoginPage(driver).isDisplayed());
    }

    @Test // 1.4
    @Story("Un visiteur navigue entre la connexion et l'inscription")
    @Description("Vérifie que Précédent ramène sur la page de connexion et que Suivant ramène sur l'inscription")
    public void testNavigateBackToLogin() {
        new LoginPage(driver).open();
        RegisterPage rp = new RegisterPage(driver).open();

        rp.back();
        assertTrue(rp.isExpectedUrl("login"));

        rp.forward();
        assertTrue(rp.isExpectedUrl("inscription"));
    }

//    @Test // 2.1
//    public void testLoginFormElements() {
//        LoginPage lp = new LoginPage(driver)
//                .open();
//
//        WebElement username = waitUntil(By.name("username"));
//        assertTrue(username.isDisplayed());
//        assertEquals("Pseudo ou email", username.getDomAttribute("placeholder"));
//
//        WebElement password = waitUntil(By.name("password"));
//        assertEquals("password", password.getDomAttribute("type"));
//
//        WebElement title = waitUntil(By.tagName("h1"));
//        assertEquals("Se connecter", title.getText());
//
//        assertTrue(waitUntil(By.partialLinkText("S'inscrire")).isDisplayed());
//    }

    @Test // 3.2
    @Story("Un visiteur se connecte avec son pseudo")
    @Description("Vérifie qu'après connexion avec le pseudo jacklynhyde, son pseudo s'affiche en haut à droite")
    @Severity(SeverityLevel.BLOCKER)
    public void testLoginAsGamer() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("jacklynhyde", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("jacklynhydetest"));
    }

    @Test // 3.3
    @Story("Un visiteur se connecte avec son email")
    @Description("Vérifie qu'après connexion de l'admin, son pseudo s'affiche en haut à droite")
    @Severity(SeverityLevel.BLOCKER)
    public void testLoginWithEmail() {
        String loggedUser = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .getLoggedUserName();

        assertTrue(loggedUser.contains("admin"));
    }

    @Test // 3.4
    @Story("Un visiteur se trompe de mot de passe")
    @Description("Vérifie qu'un mauvais mot de passe laisse sur la connexion avec le message « Identifiants sont incorrects ! »")
    public void testLoginWithWrongPassword() {
        LoginPage lp = new LoginPage(driver)
                .open();

        lp.loginExpectingError("admin", "12345");

        assertTrue(lp.isExpectedUrl("error"));
        assertTrue(lp.getErrorMessage().contains("Identifiants sont incorrects !"));
    }

    @Test // 3.6
    @Story("Un utilisateur connecté se déconnecte")
    @Description("Vérifie qu'après la déconnexion, on revient sur la page de connexion")
    public void testLogout() {
        LoginPage lp = new LoginPage(driver)
                .open()
                .loginAs("admin", "123")
                .logout();

        assertTrue(lp.isDisplayed());
    }

}
