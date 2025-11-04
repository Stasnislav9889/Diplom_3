package ui.pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ui.base.BasePage;

public class StartPage extends BasePage {

    //заголовок "Собери бургер"
    private By constructorBurgerHeader = By.xpath("//h1[text() = 'Соберите бургер']");
    //кнопка "Личный кабинет"
    private By personalAccountButton = By.xpath("//p[text()='Личный Кабинет']");
    //кнопка "Войти в аккаунт"
    private By logInAccountButton = By.xpath("//button[text()='Войти в аккаунт']");
    //кнопка "Булки"
    private By breadButton = By.xpath("//span[text() = 'Булки']/..");
    //заголовок "Булки"
    private By breadsHeader = By.xpath("//h2[text() = 'Булки']");
    //кнопка "Соусы"
    private By sauceButton = By.xpath("//span[text() = 'Соусы']/..");
    //кнопка "Начинки"
    private By fillingButton = By.xpath("//span[text() = 'Начинки']/..");

    public static final String ATTRIBUTE_CLASS = "class";
    public static final String VALUE_FOR_ACTIVE_SECTION = "tab_tab_type_current__2BEPc";

    public StartPage(WebDriver driver) {
        super(driver);
    }

    @Step("Переход в личный кабинет пользователя без авторизации")
    public LoginPage clickPersonalAccountButtonWithoutAuth() {
        waitVisibilityElement(personalAccountButton);
        driver.findElement(personalAccountButton).click();
        return new LoginPage(driver);
    }

    @Step("Переход в личный кабинет пользователя с авторизацией")
    public PersonalAccountProfilePage clickPersonalAccountButtonWithAuth() {
        waitVisibilityElement(constructorBurgerHeader);
        driver.findElement(personalAccountButton).click();
        return new PersonalAccountProfilePage(driver);
    }

    @Step("Переход по кнопке «Войти в аккаунт» на главной,")
    public LoginPage clickLodInAccountButtonWithAuth() {
        waitVisibilityElement(logInAccountButton);
        driver.findElement(logInAccountButton).click();
        return new LoginPage(driver);
    }

    @Step("Получить заголовок в разделе \"Конструктор\"")
    public String getConstructorHeader() {
        waitVisibilityElement(constructorBurgerHeader);
        return driver.findElement(constructorBurgerHeader).getText();
    }

    @Step("Перейти к разделу \"Булки\"")
    public String clickButtonBreads() {
        WebElement button = driver.findElement(breadButton);
        scrollToElement(button);
        waitClickabilityElement(breadButton);
        String oldClass = button.getAttribute(ATTRIBUTE_CLASS);
        button.click();
        wait.until(driver -> !driver.findElement(breadButton).getAttribute("class").equals(oldClass));
        return button.getAttribute(ATTRIBUTE_CLASS);
    }

    @Step("Перейти к разделу \"Соусы\"")
    public String clickButtonSauces() {
        waitVisibilityElement(sauceButton);
        driver.findElement(sauceButton).click();
        return driver.findElement(sauceButton).getAttribute(ATTRIBUTE_CLASS);
    }

    @Step("Перейти к разделу \"Начинки\"")
    public String clickButtonFilling() {
        waitVisibilityElement(fillingButton);
        driver.findElement(fillingButton).click();
        return driver.findElement(fillingButton).getAttribute(ATTRIBUTE_CLASS);
    }

    @Step("Проверка видимости выбора")
    public boolean isChoiceSectionVisible(String locatorClass) {
        return locatorClass.contains(VALUE_FOR_ACTIVE_SECTION);
    }
}