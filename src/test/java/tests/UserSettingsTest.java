package tests;

import models.UserInfo;
import models.UserInfoFactory;
import org.testng.annotations.Test;

public class UserSettingsTest extends BaseTest {

    @Test
    public void successfulLoginAndCreationOfNewUser() {
        loginPage.loginToAccount(LOGIN, PASSWORD);
        headerMenuPage.selectingAndClickPageFromTheSettingsInHeaderMenu("Настройки пользователя");
        UserInfo userInfo = UserInfoFactory.get();

        userSettingsPage.createUserInfo(userInfo);

        userSettingsPage.clickSaveButton();

        userSettingsPage.userSave();


    }
}
