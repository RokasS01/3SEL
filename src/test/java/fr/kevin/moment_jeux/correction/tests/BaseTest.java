package fr.kevin.moment_jeux.correction.tests;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.io.ByteArrayInputStream;
import java.util.Map;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        // Disable the check passsword security from the web browser
        options.setExperimentalOption("prefs", Map.of(
            "profile.password_manager_leak_detection", false
        ));

        boolean headless = "true".equalsIgnoreCase(System.getenv("HEADLESS"));
        if (headless) {
            options.addArguments("--headless=new", "--no-sandbox",
                    "--disable-dev-shm-usage", "--window-size=1920,1080");
        }
        driver = new ChromeDriver(options);

        // En headless, maximize() écrase --window-size et réduit la fenêtre à 800 px de large.
        if (!headless) {
            driver.manage().window().maximize();
        }
    }

    @RegisterExtension
    AfterTestExecutionCallback screenshotOnFailure = context -> {
        if (context.getExecutionException().isPresent()) {
            Allure.addAttachment("Capture d'écran", "image/png",
                    new ByteArrayInputStream(((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.BYTES)), "png");
        }
    };

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
