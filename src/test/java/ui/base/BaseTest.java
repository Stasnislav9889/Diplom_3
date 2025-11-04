package ui.base;

import common.dto.request.UserRequest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import settings.WebDriverFactory;
import ui.pageObject.StartPage;

import static common.random.RandomData.getRandomUser;
import static settings.SettingsConstants.START_PAGE;

public class BaseTest {

    protected WebDriver driver;
    protected UserRequest user;
    protected StartPage startPage;

    @BeforeEach
    protected void setUp() {

        String browser = System.getProperty("browser", "chrome");
        driver = WebDriverFactory.getDriver(browser);
        driver.get(START_PAGE);
        user = getRandomUser();
        startPage = new StartPage(driver);
    }

    @AfterEach
    protected void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}