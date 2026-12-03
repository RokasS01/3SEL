package fr.kevin.moment_jeux.selenium.tests;

import fr.kevin.moment_jeux.selenium.pages.LoginPage;
import fr.kevin.moment_jeux.selenium.pages.RegisterPage;
import fr.kevin.moment_jeux.repository.UserRepository;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Inscription")
public class RegisterTest extends BaseTest {

    private static final String PASSWORD = "gamer123";

    @Autowired
    private UserRepository userRepository;

    private String nickname;

    @AfterEach
    @Override
    public void tearDown() {
        try {
            if (nickname != null) {
                userRepository.findByNickname(nickname).ifPresent(userRepository::delete);
            }
        } finally {
            super.tearDown();
        }
    }

    @Test // 3.7
    @Story("Un utilisateur s'inscrit")
    @Description("Un utilisateur s'inscrit puis se connecte normalement avec ses identifiants")
    public void testRegisterNewGamer() {
        nickname = "gamer_" + UUID.randomUUID().toString().substring(0, 8);

        LoginPage lp = new RegisterPage(driver)
                .open()
                .fillForm(
                    nickname,
                    nickname + "@gmail.com",
                    "10102000",
                    PASSWORD
                )
                .submit();

        assertTrue(lp.getFlashMessage().contains("Votre compte a été créé avec succès !"));

        String loggedUser = lp.loginAs(nickname, PASSWORD)
                .getLoggedUserName();

        assertTrue(loggedUser.contains(nickname));
    }

    @Test
    @Story("Un utilisateur s'inscrit")
    @Description("Un utilisateur valide le formulaire sans renseigner les champs")
    void testRegisterWithEmptyForm() {
        List<String> errors = new RegisterPage(driver)
                .open()
                .submitExpectingErrors()
                .getErrorMessages();

        assertEquals(4, errors.size());
        assertTrue(errors.contains("Le pseudo est obligatoire"));
    }

    @Test
    @Story("Un utilisateur s'inscrit")
    @Description("Un utilisateur valide le formulaire avec un pseudo invalide")
    void testRegisterWithInvalidNickname() {
        String error = new RegisterPage(driver)
                .open()
                .fillForm("é", "invalid@test.fr", "10102000", "123")
                .submitExpectingErrors()
                .getNicknameError();

        assertTrue(error.startsWith("Le pseudo doit contenir entre 3 et 30 caractères"));
    }
}
