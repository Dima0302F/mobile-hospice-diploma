package ru.edu.qamid.page;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import io.qameta.allure.kotlin.Allure;
import ru.edu.qamid.R;
import ru.edu.qamid.data.WaitId;

public class TopBarPage {

    private final int mainMenuButtonId = R.id.main_menu_image_button;
    private final int ourMissionButtonId = R.id.our_mission_image_button;
    private final int profileButtonId = R.id.authorization_image_button;

    public void openMainMenu() {
        Allure.step("Клик по кнопке бокового меню навигации");
        WaitId.waitForElement(mainMenuButtonId);
        onView(withId(mainMenuButtonId)).perform(click());
    }

    public void goToMainFromMenu() {
        Allure.step("Переход в раздел «Главная» через меню");
        openMainMenu();
        onView(withText("Главная")).perform(click());
    }

    public void goToNewsFromMenu() {
        Allure.step("Переход в раздел «Новости» через меню");
        openMainMenu();
        onView(withText("Новости")).perform(click());
    }

    public void goToOurMission() {
        Allure.step("Переход в раздел тематических цитат по иконке бабочки");
        WaitId.waitForElement(ourMissionButtonId);
        onView(withId(ourMissionButtonId)).perform(click());
    }

    public void logOut() {
        Allure.step("Выход из учётной записи пользователя");
        WaitId.waitForElement(profileButtonId);
        onView(withId(profileButtonId)).perform(click());
        onView(withText("Выйти")).check(matches(isDisplayed())).perform(click());
    }
}
