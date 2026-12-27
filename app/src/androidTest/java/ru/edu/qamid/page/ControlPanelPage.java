package ru.edu.qamid.page;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.doesNotExist;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasDescendant;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withParent;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;

import io.qameta.allure.kotlin.Allure;
import ru.edu.qamid.R;
import ru.edu.qamid.data.WaitId;

public class ControlPanelPage {

    private final int addNewsButtonId = R.id.add_news_image_view;
    private final int categoryInputId = R.id.news_category_auto_complete;
    private final int titleInputId = R.id.news_title_edit_text;
    private final int publishDateInputId = R.id.news_publish_date_edit_text;
    private final int publishTimeInputId = R.id.news_publish_time_edit_text;
    private final int descriptionInputId = R.id.news_description_edit_text;
    private final int activeSwitchId = R.id.news_active_switch;
    private final int saveButtonId = R.id.news_save_button;
    private final int cancelButtonId = R.id.news_cancel_button;

    public void waitForControlPanel() {
        Allure.step("Ожидание загрузки «Панели управления»");
        WaitId.waitForElement(addNewsButtonId);
    }

    public void clickAddNewsButton() {
        Allure.step("Клик по кнопке добавления новости «+»");
        waitForControlPanel();
        onView(withId(addNewsButtonId)).perform(click());
        WaitId.waitForElement(saveButtonId);
    }

    public void selectCategory(String category) {
        Allure.step("Выбор категории новости: " + category);
        onView(withId(categoryInputId)).perform(replaceText(category), closeSoftKeyboard());
    }

    public void enterTitle(String title) {
        Allure.step("Ввод заголовка новости: " + title);
        onView(withId(titleInputId)).perform(replaceText(title), closeSoftKeyboard());
    }

    public void selectCurrentPublishDate() {
        Allure.step("Выбор текущей даты публикации");
        onView(withId(publishDateInputId)).perform(click());
        onView(withText("ОК")).perform(click());
    }

    public void selectCurrentPublishTime() {
        Allure.step("Выбор текущего времени публикации");
        onView(withId(publishTimeInputId)).perform(click());
        onView(withText("ОК")).perform(click());
    }

    public void enterDescription(String description) {
        Allure.step("Ввод описания новости: " + description);
        onView(withId(descriptionInputId)).perform(replaceText(description), closeSoftKeyboard());
    }

    public void clickActiveSwitch() {
        Allure.step("Переключение статуса «Активна / Не активна»");
        onView(withId(activeSwitchId)).perform(scrollTo(), click());
    }

    public void clickSaveButton() {
        Allure.step("Клик по кнопке «СОХРАНИТЬ»");
        onView(withId(saveButtonId)).perform(scrollTo(), click());
    }

    public void clickCancelButton() {
        Allure.step("Клик по кнопке «ОТМЕНА»");
        onView(withId(cancelButtonId)).perform(scrollTo(), click());
    }

    public void checkStillOnCreateEditScreen() {
        Allure.step("Проверка, что форма создания новости не закрылась при ошибке валидации");
        onView(withId(saveButtonId)).check(matches(isDisplayed()));
    }

    public void checkNewsWithTitleDisplayed(String title) {
        Allure.step("Проверка наличия новости с заголовком: " + title);
        waitForControlPanel();
        onView(withText(title)).check(matches(isDisplayed()));
    }

    public void clickEditNewsByTitle(String title) {
        Allure.step("Клик по иконке редактирования новости: " + title);
        waitForControlPanel();
        onView(allOf(
                withId(R.id.news_item_edit_image_view),
                withParent(hasDescendant(withText(title)))
        )).perform(click());
        WaitId.waitForElement(saveButtonId);
    }

    public void clickDeleteNewsByTitle(String title) {
        Allure.step("Удаление новости с заголовком: " + title);
        waitForControlPanel();
        onView(allOf(
                withId(R.id.news_item_delete_image_view),
                withParent(hasDescendant(withText(title)))
        )).perform(click());
        onView(withText("OK")).perform(click());
    }

    public void checkNewsNotDisplayed(String title) {
        Allure.step("Проверка отсутствия удалённой новости: " + title);
        waitForControlPanel();
        onView(withText(title)).check(doesNotExist());
    }
}
