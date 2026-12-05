package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @DataProvider(name = "Данные для негативных тестов формы авторизации")
    public Object[][] inputForITechTask() {
        return new Object[][]{
                {"false@Login", PASSWORD, "Неправильный пароль или имя пользователя. Посмотрите, что можно сделать."},
                {LOGIN, "falsePassword", "Неправильный пароль или имя пользователя. Посмотрите, что можно сделать."},
                {"false@Login", "falsePassword", "Неправильный пароль или имя пользователя. Посмотрите, что можно сделать."},
                {"", "", "Чтобы войти, укажите имя пользователя"},
                {"", PASSWORD, "Чтобы войти, укажите имя пользователя"},
                {"      ", PASSWORD, "Чтобы войти, укажите имя пользователя"},
                {LOGIN, "      ", "Чтобы войти, укажите пароль"},
                {LOGIN, "", "Чтобы войти, укажите пароль"},
        };
    }

    @Test(enabled = false)
    public void authWithValidData() {
        loginPage.loginToAccount(LOGIN, PASSWORD);
        assertTrue(loginPage.homePageIsDisplayed());
    }

    @Test(description = "Проверка входа")
    public void authWithSpacesBeforeValidLoginAndValidPassword() {
        loginPage.loginToAccount("   " + LOGIN, "  " + PASSWORD);
        assertTrue(loginPage.homePageIsDisplayed());
    }

    @Test
    public void authWithSpacesAfterValidLoginAndValidPassword() {
        loginPage.loginToAccount(LOGIN + "   ", PASSWORD + "   ");
        assertTrue(loginPage.homePageIsDisplayed());
    }

    @Test(dataProvider = "Данные для негативных тестов формы авторизации")
    public void negativAythTests(String userName, String password, String errorMessage) {
        loginPage.loginToAccount(userName, password);
        assertEquals(loginPage.errorMessage(), errorMessage);
    }
}

