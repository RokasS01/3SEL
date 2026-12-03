package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.nio.file.Path;

public class UploadImagePage extends AuthenticatedPage {

    private final By fileInput = By.cssSelector("input[type='file'][name='file']");
    private final By submitButton = By.cssSelector("input[type='submit']");

    public UploadImagePage(WebDriver driver) {
        super(driver);
    }

    public GamePage uploadImage(Path image) {
        driver.findElement(fileInput).sendKeys(image.toAbsolutePath().toString());
        clickAndWaitReload(submitButton);
        return new GamePage(driver);
    }

}
