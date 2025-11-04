package ui.pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ui.base.BasePage;

public class PersonalAccountProfilePage extends BasePage {

    //кнопка выйти
    private By logOutButton = By.xpath("//button[text()='Выход']");
    //поле "Имя"
    private By fieldName = By.xpath("//label[text() = 'Имя']/following-sibling::input");
    //поле "Логин"
    private By fieldLogin = By.xpath("//label[text() = 'Логин']/following-sibling::input");
    //кнопка "Конструктор"
    private By constructorButton = By.xpath("//p[text() = 'Конструктор']");
    //кнопка Логотип
    private By logoButton = By.cssSelector(".AppHeader_header__logo__2D0X2");

    // атрибут для получения значения из полей в профиле
    public static final String VALUE = "value";

    public PersonalAccountProfilePage(WebDriver driver) {
        super(driver);
    }

    @Step("Получить имя пользователя")
    public String getName() {
        waitVisibilityElement(fieldName);
        return driver.findElement(fieldName).getAttribute(VALUE);
    }

    @Step("Получить логин пользователя")
    public String getLogin() {
        waitVisibilityElement(fieldLogin);
        return driver.findElement(fieldLogin).getAttribute(VALUE);
    }

    @Step("Выйти из аккаунта")
    public LoginPage clickLogOut() {
        waitVisibilityElement(logOutButton);
        driver.findElement(logOutButton).click();
        return new LoginPage(driver);
    }

    @Step("Перейти на стартовую страницу при нажатии на кнопку \"Конструктор\"")
    public StartPage clickConstructorButton() {
        waitVisibilityElement(constructorButton);
        driver.findElement(constructorButton).click();
        return new StartPage(driver);
    }

    @Step("Перейти на стартовую страницу при нажатии на логотип")
    public StartPage clickLogoButton() {
        waitVisibilityElement(logoButton);
        driver.findElement(logoButton).click();
        return new StartPage(driver);
    }
}
