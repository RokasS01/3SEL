package fr.kevin.moment_jeux.correction.pages;

import io.qameta.allure.Param;
import io.qameta.allure.Step;
import io.qameta.allure.model.Parameter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By buttonSubmit = By.cssSelector("button[type='submit']");
    private final By heading = By.tagName("h1");
    private final By registerLink = By.partialLinkText("S'inscrire");
    private final By errorMessage = By.cssSelector("p.invalid-feedback");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ouvrir la page de connexion")
    public LoginPage open() {
        goTo(LOGIN_PATH);
        return this;
    }

    @Step("Se connecter avec \"{login}\"")
    public HomePage loginAs(String login,
                            @Param(mode = Parameter.Mode.MASKED) String pwd) {
        fillForm(login, pwd);
        clickAndWaitReload(buttonSubmit);
        return new HomePage(driver);
    }

    @Step("Se connecter avec \"{login}\" en appuyant sur Entrée")
    public HomePage loginWithEnter(String login,
                                   @Param(mode = Parameter.Mode.MASKED) String pwd) {
        fillForm(login, pwd);
        keyEnterAndWaitReload(password);
        return new HomePage(driver);
    }

    @Step("Tenter de se connecter avec \"{login}\" et de mauvais identifiants")
    public void loginExpectingError(String login,
                                    @Param(mode = Parameter.Mode.MASKED) String pwd) {
        fillForm(login, pwd);
        click(buttonSubmit);
        isExpectedUrl("error");
    }

    private void fillForm(String login, String pwd) {
        type(username, login);
        type(password, pwd);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public String getUsernamePlaceholder() {
        return waitVisible(username).getDomAttribute("placeholder");
    }

    public String getPasswordFieldType() {
        return waitVisible(password).getDomAttribute("type");
    }

    public String getHeading() {
        return getText(heading);
    }

    public boolean hasRegisterLink() {
        return isPresent(registerLink);
    }

    public RegisterPage goToRegister() {
        clickAndWaitReload(registerLink);
        return new RegisterPage(driver);
    }

    public boolean isDisplayed() {
        return isExpectedUrl(LOGIN_PATH) && isPresent(username);
    }

}
