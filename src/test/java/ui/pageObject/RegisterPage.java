package ui.pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ui.base.BasePage;

public class RegisterPage extends BasePage {

    // Название заголовка на странице
    private By headerName = By.xpath("//h2[text() = 'Регистрация']");
    //кнопка "Зарегистрироваться"
    private By registrationButton = By.xpath("//button[text() = 'Зарегистрироваться']");
    //кнопка "Войти"
    private By authButton = By.xpath("//a[text()='Войти']");
    //поле "Имя"
    private By fieldName = By.xpath("//label[text() = 'Имя']/following-sibling::input");
    //поле "Email"
    private By fieldEmail = By.xpath("//label[text() = 'Email']/following-sibling::input");
    //поле "Пароль"
    private By fieldPassword = By.xpath("//label[text() = 'Пароль']/following-sibling::input");
    //сообщение о неверном пароле
    private By errorMessageForPassword = By.cssSelector(".input__error.text_type_main-default");


    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    @Step("Зарегистрировать нового пользователя")
    public LoginPage registrationNewUser(String name, String email, String password) {
        waitVisibilityElement(headerName);
        driver.findElement(fieldName).sendKeys(name);
        driver.findElement(fieldEmail).sendKeys(email);
        driver.findElement(fieldPassword).sendKeys(password);
        driver.findElement(registrationButton).click();
        return new LoginPage(driver);
    }

    @Step("Получить сообщение об ошибке при регистрации нового пользователя с невалидным паролем")
    public String registrationNewUserWithInvalidPass(String name, String email, String password) {
        waitVisibilityElement(headerName);
        driver.findElement(fieldName).sendKeys(name);
        driver.findElement(fieldEmail).sendKeys(email);
        driver.findElement(fieldPassword).sendKeys(password);
        driver.findElement(registrationButton).click();
        waitVisibilityElement(errorMessageForPassword);
        return driver.findElement(errorMessageForPassword).getText();
    }

    @Step("Перейти к форме авторизации")
    public LoginPage clickAuthorizationButton() {
        waitVisibilityElement(authButton);
        driver.findElement(authButton).click();
        return new LoginPage(driver);
    }
}
