package ui.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.base.BaseAuthTest;
import ui.pageObject.PersonalAccountProfilePage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AuthorizationTests extends BaseAuthTest {

    public static final String HEADER_LOGIN_PAGE = "Вход";

    @Test
    @DisplayName("Проверка успешной авторизации по кнопке «Войти в аккаунт» на главной")
    public void checkSuccessesAuthUsingLogInToAccountButton() {
        String login = startPage.clickPersonalAccountButtonWithoutAuth()
                .authorizationUser(user.getEmail(), user.getPassword())
                .clickPersonalAccountButtonWithAuth()
                .getLogin();

        assertEquals(user.getEmail(), login);
    }

    @Test
    @DisplayName("Проверка успешной авторизации через кнопку «Личный кабинет»")
    public void checkSuccessesAuthUsingPersonalAccountButton() {
        String login = startPage.clickLodInAccountButtonWithAuth()
                .authorizationUser(user.getEmail(), user.getPassword())
                .clickPersonalAccountButtonWithAuth()
                .getLogin();

        assertEquals(user.getEmail(), login);
    }

    @Test
    @DisplayName("Проверка успешной авторизации через кнопку в форме регистрации")
    public void checkSuccessesAuthUsingButtonFromRegistration() {
        String login = startPage.clickPersonalAccountButtonWithoutAuth()
                .clickRegistrationButton()
                .clickAuthorizationButton()
                .authorizationUser(user.getEmail(), user.getPassword())
                .clickPersonalAccountButtonWithAuth()
                .getLogin();

        assertEquals(user.getEmail(), login);
    }

    @Test
    @DisplayName("Проверка успешной авторизации через кнопку в форме восстановления пароля")
    public void checkSuccessesAuthUsingButtonFromPasswordRecovery() {
        String login = startPage.clickPersonalAccountButtonWithoutAuth()
                .clickPasswordRecoveryButton()
                .clickAuthorizationButton()
                .authorizationUser(user.getEmail(), user.getPassword())
                .clickPersonalAccountButtonWithAuth()
                .getLogin();

        assertEquals(user.getEmail(), login);
    }

    @Test
    @DisplayName("Проверка выхода по кнопке «Выйти» в личном кабинете.")
    public void checkSuccessesLogOut() {
        PersonalAccountProfilePage account = startPage.clickPersonalAccountButtonWithoutAuth()
                .authorizationUser(user.getEmail(), user.getPassword())
                .clickPersonalAccountButtonWithAuth();

        String login = account.getLogin();
        String actualHeader = account.clickLogOut().getHeader();

        assertEquals(user.getEmail(), login);
        assertEquals(HEADER_LOGIN_PAGE, actualHeader);
    }
}