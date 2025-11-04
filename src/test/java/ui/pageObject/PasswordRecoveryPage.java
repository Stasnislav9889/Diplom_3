package ui.pageObject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ui.base.BasePage;

public class PasswordRecoveryPage extends BasePage {

    //кнопка "Войти"
    private By authButton = By.xpath("//a[text()='Войти']");

    public PasswordRecoveryPage(WebDriver driver) {
        super(driver);
    }

    @Step("Перейти к форме авторизации")
    public LoginPage clickAuthorizationButton() {
        waitVisibilityElement(authButton);
        driver.findElement(authButton).click();
        return new LoginPage(driver);
    }
}
