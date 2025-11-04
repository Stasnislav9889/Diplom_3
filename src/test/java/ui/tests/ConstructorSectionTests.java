package ui.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ui.base.BaseTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ConstructorSectionTests extends BaseTest {

    @Test
    @DisplayName("Проверка успешного перехода к разделу \"Булки\"")
    public void checkSuccessesTransitionToSectionBreads() {
        startPage.clickButtonSauces();
        String breadSection = startPage.clickButtonBreads();
        boolean isActiveSection = startPage.isChoiceSectionVisible(breadSection);

        assertTrue(isActiveSection);
    }

    @Test
    @DisplayName("Проверка успешного перехода к разделу \"Соусы\"")
    public void checkSuccessesTransitionToSectionSauces() {
        String saucesSection = startPage.clickButtonSauces();
        boolean isActiveSection = startPage.isChoiceSectionVisible(saucesSection);

        assertTrue(isActiveSection);
    }

    @Test
    @DisplayName("Проверка успешного перехода к разделу \"Начинки\"")
    public void checkSuccessesTransitionToSectionFillings() {
        String fillingsSection = startPage.clickButtonFilling();
        boolean isActiveSection = startPage.isChoiceSectionVisible(fillingsSection);

        assertTrue(isActiveSection);
    }
}
