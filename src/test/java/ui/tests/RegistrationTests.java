package ui.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.base.BaseTest;
import ui.pageObject.PersonalAccountProfilePage;

import static common.random.RandomData.getInvalidPassword;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegistrationTests extends BaseTest {

    public static final String EXPECT_ERROR_MESSAGE = "Некорректный пароль";

    @Test
    @DisplayName("Проверка успешной регистрации")
    public void checkSuccessesRegistration() {
        PersonalAccountProfilePage account = startPage.clickPersonalAccountButtonWithoutAuth()
                .clickRegistrationButton()
                .registrationNewUser(user.getName(), user.getEmail(), user.getPassword())
                .authorizationUser(user.getEmail(), user.getPassword())
                .clickPersonalAccountButtonWithAuth();
        String login = account.getLogin();
        String name = account.getName();

        assertEquals(user.getEmail(), login);
        assertEquals(user.getName(), name);
    }

    @Test
    @DisplayName("Проверка сообщения об ошибке при регистрации с невалидным паролем")
    public void checkErrorMessageWhenRegistrationWithInvalidPassword() {
        String invalidPassword = getInvalidPassword();
        String errorMessage = startPage.clickPersonalAccountButtonWithoutAuth()
                .clickRegistrationButton()
                .registrationNewUserWithInvalidPass(user.getName(), user.getEmail(), invalidPassword);

        assertEquals(EXPECT_ERROR_MESSAGE, errorMessage);
    }
}
