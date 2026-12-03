package fr.kevin.moment_jeux.selenium.tests;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@ActiveProfiles("test")
public abstract class BaseTest {

    protected WebDriver driver;

    @RegisterExtension
    AfterTestExecutionCallback screenshotOnFailure = context -> {
        if (context.getExecutionException().isPresent() && driver != null) {
            Allure.addAttachment("Capture d'écran", "image/png",
                    new ByteArrayInputStream(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES)), "png");
        }
    };

    @BeforeEach
    public void setUp() throws IOException {
        String browser = System.getenv().getOrDefault("BROWSER", "chrome");
        boolean headless = Boolean.parseBoolean(System.getenv("HEADLESS"));
        String gridUrl = System.getenv("GRID_URL");

        if (browser.equals("firefox")) {
            FirefoxOptions options = new FirefoxOptions();
            options.addArguments("--width=1920", "--height=1080");
            options.addPreference("intl.accept_languages", "fr-FR, fr");
            if (headless) {
                options.addArguments("-headless");
            }
            if (gridUrl != null) {
                driver = createRemoteDriver(gridUrl, options);
            } else {
                driver = new FirefoxDriver(options);
            }
        } else {
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs", Map.of(
                "profile.password_manager_leak_detection", false
            ));
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--lang=fr-FR");
            if (headless) {
                options.addArguments(
                    "--headless=new",
                    "--no-sandbox",
                    "--disable-dev-shm-usage"
                );
            }
            if (gridUrl != null) {
                driver = createRemoteDriver(gridUrl, options);
            } else {
                driver = new ChromeDriver(options);
            }
        }
        writeAllureEnvironment(driver, gridUrl);
    }

    private WebDriver createRemoteDriver(String gridUrl, Capabilities options) throws MalformedURLException {
        RemoteWebDriver remote = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
        remote.setFileDetector(new LocalFileDetector());
        return remote;
    }

    private static synchronized void writeAllureEnvironment(WebDriver driver, String gridUrl) throws IOException {
        Capabilities capabilities = ((RemoteWebDriver) driver).getCapabilities();
        String content = "Navigateur=" + capabilities.getBrowserName() + "\n"
                + "Version=" + capabilities.getBrowserVersion() + "\n"
                + "Grid=" + (gridUrl != null ? gridUrl : "aucune (local)") + "\n";
        Path file = Path.of(System.getProperty("allure.results.directory", "target/allure-results"), "environment.properties");
        Files.createDirectories(file.getParent());
        Files.writeString(file, content);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
