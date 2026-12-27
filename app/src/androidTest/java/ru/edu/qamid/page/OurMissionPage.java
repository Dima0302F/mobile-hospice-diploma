package ru.edu.qamid.page;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.contrib.RecyclerViewActions;

import io.qameta.allure.kotlin.Allure;
import ru.edu.qamid.R;
import ru.edu.qamid.data.WaitId;

public class OurMissionPage {

    private final int titleId = R.id.our_mission_title_text_view;
    private final int quotesRecyclerId = R.id.our_mission_item_list_recycler_view;

    public void waitForOurMissionScreen() {
        Allure.step("Ожидание загрузки экрана «Главное – жить любя»");
        WaitId.waitForElement(titleId);
    }

    public void checkOurMissionScreenDisplayed() {
        Allure.step("Проверка отображения заголовка и списка тематических цитат");
        waitForOurMissionScreen();
        onView(withId(titleId)).check(matches(isDisplayed()));
        onView(withId(quotesRecyclerId)).check(matches(isDisplayed()));
    }

    public void clickQuoteAtPosition(int position) {
        Allure.step("Клик по карточке цитаты на позиции: " + position);
        waitForOurMissionScreen();
        onView(withId(quotesRecyclerId)).perform(RecyclerViewActions.actionOnItemAtPosition(position, click()));
    }
}
