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
import ru.edu.qamid.page.ControlPanelPage;
import ru.edu.qamid.page.MainPage;
import ru.edu.qamid.page.NewsPage;
import ru.edu.qamid.page.TopBarPage;
import ru.edu.qamid.ui.AppActivity;

@Epic("Мобильный хоспис")
@Feature("Работа с новостями и Панель управления")
@RunWith(AndroidJUnit4.class)
public class NewsTest {

    @Rule
    public ActivityScenarioRule<AppActivity> activityRule =
            new ActivityScenarioRule<>(AppActivity.class);

    @Rule
    public ScreenshotRule screenshotRule =
            new ScreenshotRule(ScreenshotRule.Mode.FAILURE, "ss_end");

    private final AuthorizationPage authorizationPage = new AuthorizationPage();
    private final MainPage mainPage = new MainPage();
    private final TopBarPage topBarPage = new TopBarPage();
    private final NewsPage newsPage = new NewsPage();
    private final ControlPanelPage controlPanelPage = new ControlPanelPage();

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
    @Story("Навигация и просмотр новостей")
    @DisplayName("TC-13 & TC-14: Переход в раздел «Новости» по кнопке «ВСЕ НОВОСТИ» и через меню")
    @Description("Проверка перехода в раздел новостей с главного экрана и через боковое меню")
    public void shouldNavigateToNewsSection() {
        mainPage.clickAllNewsButton();
        newsPage.checkNewsScreenDisplayed();
        topBarPage.goToMainFromMenu();
        mainPage.checkMainScreenDisplayed();
        topBarPage.goToNewsFromMenu();
        newsPage.checkNewsScreenDisplayed();
    }

    @Test
    @Story("Просмотр и сортировка новостей")
    @DisplayName("TC-16 & TC-17: Сортировка и раскрытие карточки новости")
    @Description("Проверка сортировки списка новостей и раскрытия описания первой новости")
    public void shouldSortAndExpandNewsCard() {
        mainPage.clickAllNewsButton();
        newsPage.clickSortButton();
        newsPage.clickFirstNewsCard();
        newsPage.checkNewsScreenDisplayed();
    }

    @Test
    @Story("Фильтрация новостей")
    @DisplayName("TC-18 & TC-22: Фильтрация новостей по категории и отмена фильтрации")
    @Description("Проверка применения фильтра по категории и закрытия фильтра по кнопке ОТМЕНА")
    public void shouldFilterNewsByCategoryAndCancel() {
        mainPage.clickAllNewsButton();
        newsPage.openFilterScreen();
        newsPage.selectFilterCategory(TestData.CATEGORY_BIRTHDAY);
        newsPage.clickApplyFilter();
        newsPage.checkNewsScreenDisplayed();

        newsPage.openFilterScreen();
        newsPage.clickCancelFilter();
        newsPage.checkNewsScreenDisplayed();
    }

    @Test
    @Story("Негативные сценарии фильтрации")
    @DisplayName("TC-20: Валидация фильтра при указании только одной даты периода")
    @Description("Проверка появления диалога «Неверно указан период» при одной пустой дате")
    public void shouldShowErrorWhenOnlyOneDateSelectedInFilter() {
        mainPage.clickAllNewsButton();
        newsPage.openFilterScreen();
        newsPage.selectStartDateToday();
        newsPage.clickApplyFilter();
        newsPage.checkInvalidPeriodDialogDisplayed();
    }

    @Test
    @Story("Негативные сценарии создания новости")
    @DisplayName("TC-25: Валидация формы создания новости при пустых полях")
    @Description("Проверка невозможности сохранения новости с незаполненными обязательными полями")
    public void shouldNotCreateNewsWithEmptyFields() {
        mainPage.clickAllNewsButton();
        newsPage.openControlPanel();
        controlPanelPage.clickAddNewsButton();
        controlPanelPage.clickSaveButton();
        controlPanelPage.checkStillOnCreateEditScreen();
    }

    @Test
    @Story("CRUD-операции в Панели управления")
    @DisplayName("TC-24, TC-30, TC-32: Создание, редактирование и удаление новости")
    @Description("Полный цикл работы с новостью: создание, изменение заголовка и удаление")
    public void shouldCreateEditAndDeleteNews() {
        String uniqueTitle = TestData.NEWS_TITLE + " " + (System.currentTimeMillis() % 10000);
        String editedTitle = TestData.NEWS_TITLE_EDITED + " " + (System.currentTimeMillis() % 10000);

        mainPage.clickAllNewsButton();
        newsPage.openControlPanel();

        // Создание
        controlPanelPage.clickAddNewsButton();
        controlPanelPage.selectCategory(TestData.CATEGORY_ANNOUNCEMENT);
        controlPanelPage.enterTitle(uniqueTitle);
        controlPanelPage.selectCurrentPublishDate();
        controlPanelPage.selectCurrentPublishTime();
        controlPanelPage.enterDescription(TestData.NEWS_DESCRIPTION);
        controlPanelPage.clickSaveButton();
        controlPanelPage.checkNewsWithTitleDisplayed(uniqueTitle);

        // Редактирование
        controlPanelPage.clickEditNewsByTitle(uniqueTitle);
        controlPanelPage.enterTitle(editedTitle);
        controlPanelPage.enterDescription(TestData.NEWS_DESCRIPTION_EDITED);
        controlPanelPage.clickSaveButton();
        controlPanelPage.checkNewsWithTitleDisplayed(editedTitle);

        // Удаление
        controlPanelPage.clickDeleteNewsByTitle(editedTitle);
        controlPanelPage.checkNewsNotDisplayed(editedTitle);
    }
    @Test
    @Story("Тесты, выявляющие дефекты приложения")
    @DisplayName("TC-29: Валидация при создании новости только из пробелов (выявление бага)")
    @Description("Проверка, что приложение запрещает сохранять новость с заголовком и описанием из пробелов (падает из-за бага отсутствия trim-валидации)")
    public void shouldNotCreateNewsWithOnlySpaces() {
        mainPage.clickAllNewsButton();
        newsPage.openControlPanel();
        controlPanelPage.clickAddNewsButton();
        controlPanelPage.selectCategory(TestData.CATEGORY_ANNOUNCEMENT);
        controlPanelPage.enterTitle("     ");
        controlPanelPage.selectCurrentPublishDate();
        controlPanelPage.selectCurrentPublishTime();
        controlPanelPage.enterDescription("     ");
        controlPanelPage.clickSaveButton();
        controlPanelPage.checkStillOnCreateEditScreen();
    }
}
