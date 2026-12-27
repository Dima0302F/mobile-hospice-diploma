package ru.edu.qamid.page;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.espresso.contrib.RecyclerViewActions;

import io.qameta.allure.kotlin.Allure;
import ru.edu.qamid.R;
import ru.edu.qamid.data.WaitId;

public class NewsPage {

    private final int newsRecyclerId = R.id.news_list_recycler_view;
    private final int sortButtonId = R.id.news_sort_button;
    private final int filterButtonId = R.id.news_filter_button;
    private final int editNewsButtonId = R.id.news_edit_button;

    private final int filterCategoryInputId = R.id.filter_news_category_auto_complete;
    private final int filterDateStartId = R.id.filter_news_date_start_edit_text;
    private final int filterApplyButtonId = R.id.filter_news_apply_button;
    private final int filterCancelButtonId = R.id.filter_news_cancel_button;

    public void waitForNewsScreen() {
        Allure.step("Ожидание загрузки раздела «Новости»");
        WaitId.waitForElement(filterButtonId);
    }

    public void checkNewsScreenDisplayed() {
        Allure.step("Проверка отображения раздела «Новости»");
        waitForNewsScreen();
        onView(withText("Новости")).check(matches(isDisplayed()));
        onView(withId(filterButtonId)).check(matches(isDisplayed()));
    }

    public void clickSortButton() {
        Allure.step("Клик по кнопке сортировки новостей");
        onView(withId(sortButtonId)).perform(click());
    }

    public void openFilterScreen() {
        Allure.step("Открытие экрана фильтрации новостей");
        onView(withId(filterButtonId)).perform(click());
        WaitId.waitForElement(filterApplyButtonId);
    }

    public void selectFilterCategory(String category) {
        Allure.step("Выбор категории в фильтре: " + category);
        onView(withId(filterCategoryInputId)).perform(replaceText(category), closeSoftKeyboard());
    }

    public void selectStartDateToday() {
        Allure.step("Выбор текущей начальной даты в фильтре");
        onView(withId(filterDateStartId)).perform(click());
        onView(withText("ОК")).perform(click());
    }

    public void clickApplyFilter() {
        Allure.step("Нажатие кнопки «ФИЛЬТРОВАТЬ»");
        onView(withId(filterApplyButtonId)).perform(click());
    }

    public void clickCancelFilter() {
        Allure.step("Нажатие кнопки «ОТМЕНА» в фильтре");
        onView(withId(filterCancelButtonId)).perform(click());
    }

    public void checkInvalidPeriodDialogDisplayed() {
        Allure.step("Проверка появления окна «Неверно указан период»");
        onView(withText("Неверно указан период")).check(matches(isDisplayed()));
        onView(withText("OK")).perform(click());
    }

    public void clickFirstNewsCard() {
        Allure.step("Клик по первой карточке новости для раскрытия описания");
        WaitId.waitForElement(newsRecyclerId);
        onView(withId(newsRecyclerId)).perform(RecyclerViewActions.actionOnItemAtPosition(0, click()));
    }

    public void openControlPanel() {
        Allure.step("Переход в «Панель управления» новостями");
        waitForNewsScreen();
        onView(withId(editNewsButtonId)).perform(click());
    }
}
