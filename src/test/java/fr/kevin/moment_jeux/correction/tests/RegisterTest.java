package fr.kevin.moment_jeux.correction.tests;

import fr.kevin.moment_jeux.correction.pages.LoginPage;
import fr.kevin.moment_jeux.correction.pages.RegisterPage;
import fr.kevin.moment_jeux.repository.UserRepository;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Inscription")
public class RegisterTest extends BaseTest {

    private static final String NICKNAME = "gamer123";
    private static final String PASSWORD = "gamer123";

    @Autowired
    private UserRepository userRepository;

    @AfterEach
    @Override
    public void tearDown() {
        try {
            userRepository.findByNickname(NICKNAME).ifPresent(userRepository::delete);
        } finally {
            super.tearDown();
        }
    }

    @Test // 3.7
    public void testRegisterNewGamer() {
        LoginPage lp = new RegisterPage(driver)
                .open()
                .fillForm(
                    NICKNAME,
                    "gamer123@gmail.com",
                    "10102000",
                    PASSWORD
                )
                .submit();

        assertTrue(lp.getFlashMessage().contains("Votre compte a été créé avec succès !"));

        String loggedUser = lp.loginAs(NICKNAME, PASSWORD)
                .getLoggedUserName();

        assertTrue(loggedUser.contains(NICKNAME));
    }
}
