package ui.pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ui.base.BasePage;

public final class LoginPage extends BasePage {

    //название заголовка на странице
    private By headerName = By.xpath("//h2[text() = 'Вход']");
    //кнопка "Зарегистрироваться"
    private By registrationButton = By.xpath("//a[text() = 'Зарегистрироваться']");
    //кнопка "Восстановить пароль"
    private By  passwordRecoveryButton = By.xpath("//a[text()='Восстановить пароль']");
    //кнопка "Войти"
    private By authButton = By.xpath("//button[text() = 'Войти']");
    //поле "Email"
    private By fieldEmail = By.xpath("//label[text() = 'Email']/following-sibling::input");
    //поле "Пароль"
    private By fieldPassword = By.xpath("//label[text() = 'Пароль']/following-sibling::input");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Перейти к форме регистрации")
    public RegisterPage clickRegistrationButton() {
        waitVisibilityElement(registrationButton);
        driver.findElement(registrationButton).click();
        return new RegisterPage(driver);
    }

    @Step("Перейти к форме восстановления пароля")
    public PasswordRecoveryPage clickPasswordRecoveryButton() {
        waitVisibilityElement(passwordRecoveryButton);
        driver.findElement(passwordRecoveryButton).click();
        return new PasswordRecoveryPage(driver);
    }

    @Step("Авторизоваться с email и password")
    public StartPage authorizationUser(String email, String password) {
        waitVisibilityElement(headerName);
        driver.findElement(fieldEmail).sendKeys(email);
        driver.findElement(fieldPassword).sendKeys(password);
        driver.findElement(authButton).click();
        return new StartPage(driver);
    }

    @Step("Получить заголовок страницы")
    public String getHeader() {
        waitVisibilityElement(headerName);
        return driver.findElement(headerName).getText();
    }
}