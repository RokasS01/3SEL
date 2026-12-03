package fr.kevin.moment_jeux.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.List;

public class ProfilePage extends AuthenticatedPage {

    private final By nickname = By.tagName("h1");
    private final By age = By.xpath("//h1/following-sibling::p[1]");
    private final By reviewAuthors = By.cssSelector(".main-review-card > p.text-center a");

    public ProfilePage(WebDriver driver) {
        super(driver);
    }

    public String getNickname() {
        return getText(nickname);
    }

    public String getAge() {
        return getText(age);
    }

    public List<String> getReviewAuthors() {
        return getTexts(reviewAuthors);
    }

}
