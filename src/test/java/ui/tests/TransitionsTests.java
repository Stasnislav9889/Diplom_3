package ui.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.base.BaseAuthTest;
import ui.pageObject.PersonalAccountProfilePage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransitionsTests extends BaseAuthTest {

    public static final String EXPECTED_CONSTRUCTOR_BURGER_HEADER = "Соберите бургер";

    @Test
    @DisplayName("Проверка перехода по клику на «Конструктор»")
    public void checkTransitionsFromStartPageUsingConstructorButton() {
        PersonalAccountProfilePage account = startPage.clickLodInAccountButtonWithAuth()
                .authorizationUser(user.getEmail(), user.getPassword())
                .clickPersonalAccountButtonWithAuth();
        String login = account.getLogin();
        String constructorHeader = account.clickConstructorButton().getConstructorHeader();

        assertEquals(user.getEmail(), login);
        assertEquals(EXPECTED_CONSTRUCTOR_BURGER_HEADER, constructorHeader);
    }

    @Test
    @DisplayName("Проверка перехода по клику на логотип Stellar Burgers")
    public void checkTransitionsFromStartPageUsingLogotype() {
        PersonalAccountProfilePage account = startPage.clickLodInAccountButtonWithAuth()
                .authorizationUser(user.getEmail(), user.getPassword())
                .clickPersonalAccountButtonWithAuth();

        String login = account.getLogin();
        String constructorHeader = account.clickLogoButton().getConstructorHeader();

        assertEquals(user.getEmail(), login);
        assertEquals(EXPECTED_CONSTRUCTOR_BURGER_HEADER, constructorHeader);
    }
}
