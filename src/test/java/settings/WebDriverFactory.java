package settings;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class WebDriverFactory {

    public static WebDriver getDriver(String browser) {
        if (browser == null || browser.isEmpty()) {
            throw new IllegalArgumentException("Не указан браузер");
        }

        switch (browser.toLowerCase()) {
            case "chrome": {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--no-sandbox");
                options.addArguments("--headless");
                return new ChromeDriver(options);
            }
            case "yandex": {
                String driverPath = "src/test/resources/drivers/yandexdriverMac";
                File driverFile = new File(driverPath);
                if (!driverFile.exists()) {
                    throw new IllegalStateException("Yandex driver не найден: " + driverPath +
                            ". Скачайте для macOS с https://github.com/yandex/YandexDriver/releases");
                }
                ChromeDriverService service = new ChromeDriverService.Builder()
                        .usingDriverExecutable(driverFile)
                        .build();

                ChromeOptions options = new ChromeOptions();
                options.addArguments("--no-sandbox");
                options.addArguments("--headless");
                options.setBinary("/Applications/Yandex.app/Contents/MacOS/Yandex");  // Стандартный путь; измените при необходимости
                return new ChromeDriver(service, options);
            }
            default:
                throw new IllegalArgumentException("Неизвестный браузер: " + browser);
        }
    }
}
