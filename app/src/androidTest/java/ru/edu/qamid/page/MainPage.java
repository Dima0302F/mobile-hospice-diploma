package ru.edu.qamid.page;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import io.qameta.allure.kotlin.Allure;
import ru.edu.qamid.R;
import ru.edu.qamid.data.WaitId;

public class MainPage {

    private final int newsContainerId = R.id.main_news_list_container;
    private final int allNewsButtonId = R.id.all_news_text_view;

    public void waitForMainScreen() {
        Allure.step("Ожидание загрузки главного экрана");
        WaitId.waitForElement(newsContainerId);
    }

    public void checkMainScreenDisplayed() {
        Allure.step("Проверка отображения главного экрана и блока новостей");
        waitForMainScreen();
        onView(withId(newsContainerId)).check(matches(isDisplayed()));
        onView(withId(allNewsButtonId)).check(matches(isDisplayed()));
    }

    public void clickAllNewsButton() {
        Allure.step("Клик по кнопке «ВСЕ НОВОСТИ»");
        WaitId.waitForElement(allNewsButtonId);
        onView(withId(allNewsButtonId)).perform(click());
    }
}
