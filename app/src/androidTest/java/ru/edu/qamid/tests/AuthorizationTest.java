package ru.edu.qamid.tests;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import io.qameta.allure.android.rules.ScreenshotRule;
import io.qameta.allure.kotlin.Description;
import io.qameta.allure.kotlin.Epic;
import io.qameta.allure.kotlin.Feature;
import io.qameta.allure.kotlin.Story;
import io.qameta.allure.kotlin.junit4.DisplayName;
import ru.edu.qamid.data.TestData;
import ru.edu.qamid.page.AuthorizationPage;
import ru.edu.qamid.page.MainPage;
import ru.edu.qamid.page.TopBarPage;
import ru.edu.qamid.ui.AppActivity;

@Epic("Мобильный хоспис")
@Feature("Авторизация и выход из учётной записи")
@RunWith(AndroidJUnit4.class)
public class AuthorizationTest {

    @Rule
    public ActivityScenarioRule<AppActivity> activityRule =
            new ActivityScenarioRule<>(AppActivity.class);

    @Rule
    public ScreenshotRule screenshotRule =
            new ScreenshotRule(ScreenshotRule.Mode.FAILURE, "ss_end");

    private final AuthorizationPage authorizationPage = new AuthorizationPage();
    private final MainPage mainPage = new MainPage();
    private final TopBarPage topBarPage = new TopBarPage();

    @Before
    public void setUp() {
        try {
            authorizationPage.waitForAuthorizationScreen();
        } catch (Exception e) {
            topBarPage.logOut();
            authorizationPage.waitForAuthorizationScreen();
        }
    }

    @Test
    @Story("Позитивные сценарии авторизации")
    @DisplayName("TC-02: Успешная авторизация с валидными данными")
    @Description("Проверка входа в приложение с учётными данными login2 / password2 и перехода на главный экран")
    public void shouldLoginWithValidCredentials() {
        authorizationPage.login(TestData.VALID_LOGIN, TestData.VALID_PASSWORD);
        mainPage.checkMainScreenDisplayed();
    }

    @Test
    @Story("Выход из учётной записи")
    @DisplayName("TC-12: Выход из учётной записи пользователя")
    @Description("Проверка разлогина по иконке профиля и возврата на экран авторизации")
    public void shouldLogOutSuccessfully() {
        authorizationPage.login(TestData.VALID_LOGIN, TestData.VALID_PASSWORD);
        mainPage.checkMainScreenDisplayed();
        topBarPage.logOut();
        authorizationPage.checkAuthorizationElementsDisplayed();
    }

    @Test
    @Story("Негативные сценарии авторизации")
    @DisplayName("TC-03: Авторизация с невалидными учётными данными")
    @Description("Проверка отказа во входе при вводе неверного логина и пароля")
    public void shouldNotLoginWithInvalidCredentials() {
        authorizationPage.login(TestData.INVALID_LOGIN, TestData.INVALID_PASSWORD);
        authorizationPage.checkStillOnAuthorizationScreen();
    }

    @Test
    @Story("Негативные сценарии авторизации")
    @DisplayName("TC-04: Авторизация с пустыми полями Логин и Пароль")
    @Description("Проверка валидации при попытке входа с незаполненными полями")
    public void shouldNotLoginWithEmptyFields() {
        authorizationPage.clickSignInButton();
        authorizationPage.checkStillOnAuthorizationScreen();
    }

    @Test
    @Story("Негативные сценарии авторизации")
    @DisplayName("TC-05: Авторизация при пустом поле Пароль")
    @Description("Проверка валидации при заполненном логине и пустом пароле")
    public void shouldNotLoginWithEmptyPassword() {
        authorizationPage.enterLogin(TestData.VALID_LOGIN);
        authorizationPage.clickSignInButton();
        authorizationPage.checkStillOnAuthorizationScreen();
    }

    @Test
    @Story("Негативные сценарии авторизации")
    @DisplayName("TC-06: Авторизация при пустом поле Логин")
    @Description("Проверка валидации при пустом логине и заполненном пароле")
    public void shouldNotLoginWithEmptyLogin() {
        authorizationPage.enterPassword(TestData.VALID_PASSWORD);
        authorizationPage.clickSignInButton();
        authorizationPage.checkStillOnAuthorizationScreen();
    }

    @Test
    @Story("Негативные сценарии авторизации")
    @DisplayName("TC-07: Авторизация с пробелами в начале и конце логина")
    @Description("Проверка отсутствия автоматического trim при вводе пробелов в логин")
    public void shouldNotLoginWithSpacesInLogin() {
        authorizationPage.login(TestData.LOGIN_WITH_SPACES, TestData.VALID_PASSWORD);
        authorizationPage.checkStillOnAuthorizationScreen();
    }

    @Test
    @Story("Негативные сценарии авторизации")
    @DisplayName("TC-09: Авторизация при вводе логина в верхнем регистре (КАПСОМ)")
    @Description("Проверка чувствительности логина к регистру символов")
    public void shouldNotLoginWithUpperCaseLogin() {
        authorizationPage.login(TestData.LOGIN_CAPS, TestData.VALID_PASSWORD);
        authorizationPage.checkStillOnAuthorizationScreen();
    }
}
