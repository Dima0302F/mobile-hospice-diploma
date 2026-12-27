package ru.edu.qamid.page;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isClickable;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import io.qameta.allure.kotlin.Allure;
import ru.edu.qamid.R;
import ru.edu.qamid.data.WaitId;

public class AuthorizationPage {

    private final int loginInputId = R.id.login_edit_text;
    private final int passwordInputId = R.id.password_edit_text;
    private final int signInButtonId = R.id.enter_button;

    public void waitForAuthorizationScreen() {
        Allure.step("Ожидание загрузки экрана авторизации");
        WaitId.waitForElement(loginInputId);
    }

    public void checkAuthorizationElementsDisplayed() {
        Allure.step("Проверка отображения элементов экрана авторизации");
        onView(withText("Авторизация")).check(matches(isDisplayed()));
        onView(withId(loginInputId)).check(matches(isDisplayed()));
        onView(withId(passwordInputId)).check(matches(isDisplayed()));
        onView(withId(signInButtonId)).check(matches(isDisplayed()));
        onView(withId(signInButtonId)).check(matches(isClickable()));
    }

    public void enterLogin(String login) {
        Allure.step("Ввод логина: " + login);
        onView(withId(loginInputId)).perform(replaceText(login), closeSoftKeyboard());
    }

    public void enterPassword(String password) {
        Allure.step("Ввод пароля: " + password);
        onView(withId(passwordInputId)).perform(replaceText(password), closeSoftKeyboard());
    }

    public void clickSignInButton() {
        Allure.step("Клик по кнопке ВОЙТИ");
        onView(withId(signInButtonId)).perform(click());
    }

    public void login(String login, String password) {
        Allure.step("Авторизация с логином: " + login);
        waitForAuthorizationScreen();
        enterLogin(login);
        enterPassword(password);
        clickSignInButton();
    }

    public void checkStillOnAuthorizationScreen() {
        Allure.step("Проверка, что пользователь остался на экране авторизации");
        onView(withId(signInButtonId)).check(matches(isDisplayed()));
    }
}
