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
import ru.edu.qamid.page.OurMissionPage;
import ru.edu.qamid.page.TopBarPage;
import ru.edu.qamid.ui.AppActivity;

@Epic("Мобильный хоспис")
@Feature("Тематические цитаты («Главное – жить любя»)")
@RunWith(AndroidJUnit4.class)
public class OurMissionTest {

    @Rule
    public ActivityScenarioRule<AppActivity> activityRule =
            new ActivityScenarioRule<>(AppActivity.class);

    @Rule
    public ScreenshotRule screenshotRule =
            new ScreenshotRule(ScreenshotRule.Mode.FAILURE, "ss_end");

    private final AuthorizationPage authorizationPage = new AuthorizationPage();
    private final MainPage mainPage = new MainPage();
    private final TopBarPage topBarPage = new TopBarPage();
    private final OurMissionPage ourMissionPage = new OurMissionPage();

    @Before
    public void setUp() {
        try {
            mainPage.waitForMainScreen();
        } catch (Exception e) {
            authorizationPage.login(TestData.VALID_LOGIN, TestData.VALID_PASSWORD);
            mainPage.waitForMainScreen();
        }
    }

    @Test
    @Story("Просмотр тематических цитат")
    @DisplayName("TC-34 & TC-35: Переход в раздел «Главное – жить любя» и раскрытие цитаты")
    @Description("Проверка открытия экрана цитат по иконке бабочки и раскрытия/сворачивания первой цитаты")
    public void shouldOpenOurMissionAndExpandQuote() {
        topBarPage.goToOurMission();
        ourMissionPage.checkOurMissionScreenDisplayed();
        ourMissionPage.clickQuoteAtPosition(0);
        ourMissionPage.clickQuoteAtPosition(0);
        ourMissionPage.checkOurMissionScreenDisplayed();
    }
}
