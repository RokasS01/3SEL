package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class RegisterPage extends BasePage {

    private final By nickname = By.name("nickname");
    private final By email = By.name("email");
    private final By birthedAt = By.name("birthedAt");
    private final By password = By.name("password");
    private final By submitButton = By.cssSelector("button[type='submit']");
    private final By errorMessages = By.cssSelector(".invalid-feedback");
    private final By nicknameError = By.id("nickname.errors");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage open() {
        goTo(REGISTER_PATH);
        return this;
    }

    public RegisterPage fillForm(String nickname, String email, String birthDate, String password) {
        type(this.nickname, nickname);
        type(this.email, email);
        typeDate(this.birthedAt, birthDate);
        type(this.password, password);
        return this;
    }

    public LoginPage submit() {
        clickAndWaitReload(submitButton);
        return new LoginPage(driver);
    }

    public RegisterPage submitExpectingErrors() {
        clickAndWaitReload(submitButton);
        return this;
    }

    public List<String> getErrorMessages() {
        return getTexts(errorMessages);
    }

    public String getNicknameError() {
        return getText(nicknameError);
    }

}
