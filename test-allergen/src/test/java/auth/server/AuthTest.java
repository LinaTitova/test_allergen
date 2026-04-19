package auth.server;

import config.AllureUtils;
import config.BaseTest;
import io.qameta.allure.*;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Epic("Auth")
@Feature("Authentication")
public class AuthTest extends BaseTest {

    @DataProvider
    public Object[][] invalidEmails() {
        return new Object[][] {
                {"plain"},
                {"@"},
                {"test@"},
                {"@mail.com"}
        };
    }

    @Test(dataProvider = "invalidEmails")
    @Story("Невалидные email при регистрации")
    @Severity(SeverityLevel.NORMAL)
    public void registerInvalidEmailsTest(String email) {
        Response response = AuthSteps.register(email, "123456");
        AllureUtils.attachResponse(response);

        Assert.assertTrue(response.statusCode() == 400);
    }

    @Test
    @Story("Регистрация и логин")
    @Description("Проверка: регистрация → логин")
    @Severity(SeverityLevel.CRITICAL)
    public void registerAndLoginTest() {

        String email = "test_" + System.currentTimeMillis() + "@mail.com";
        String password = "123456";

        Response register = AuthSteps.register(email, password);
        AllureUtils.attachResponse(register);
        Assert.assertEquals(register.statusCode(), 200);

        Response login = AuthSteps.login(email, password);
        AllureUtils.attachResponse(login);
        Assert.assertEquals(login.statusCode(), 200);

        String accessToken = login.jsonPath().getString("accessToken");
        String refreshToken = login.jsonPath().getString("refreshToken");

        Assert.assertNotNull(accessToken);
        Assert.assertNotNull(refreshToken);
    }

    @Test
    @Story("Полный auth flow")
    @Severity(SeverityLevel.BLOCKER)
    public void fullAuthFlowTest() {

        String email = "user_" + System.currentTimeMillis() + "@mail.com";
        String password = "123456";

        Response register = AuthSteps.register(email, password);
        AllureUtils.attachResponse(register);
        Assert.assertEquals(register.statusCode(), 200);

        Response login = AuthSteps.login(email, password);
        AllureUtils.attachResponse(login);
        Assert.assertEquals(login.statusCode(), 200);

        String refreshToken = login.jsonPath().getString("refreshToken");

        Response refresh = AuthSteps.refresh(refreshToken);
        AllureUtils.attachResponse(refresh);
        Assert.assertEquals(refresh.statusCode(), 200);

        Response logout = AuthSteps.logout(refreshToken);
        AllureUtils.attachResponse(logout);
        Assert.assertEquals(logout.statusCode(), 200);
    }

    @Test
    @Story("Неверный пароль")
    public void loginWrongPasswordTest() {
        Response response = AuthSteps.login("test@mail.com", "wrong");
        AllureUtils.attachResponse(response);

        Assert.assertTrue(response.statusCode() == 401
                || response.statusCode() == 400);
    }

    @Test
    @Story("Пользователь не найден")
    public void loginUserNotFoundTest() {
        Response response = AuthSteps.login("ghost@mail.com", "123456");
        AllureUtils.attachResponse(response);

        Assert.assertTrue(response.statusCode() == 401
                || response.statusCode() == 404);
    }

    @Test
    @Story("Дубликат регистрации")
    public void registerDuplicateTest() {
        String email = "dup_" + System.currentTimeMillis() + "@mail.com";

        AuthSteps.register(email, "123456");
        Response second = AuthSteps.register(email, "123456");
        AllureUtils.attachResponse(second);

        Assert.assertTrue(second.statusCode() == 400
                || second.statusCode() == 409);
    }

    @Test
    @Story("Пустые поля")
    public void registerEmptyFieldsTest() {
        Response response = AuthSteps.register("", "");
        AllureUtils.attachResponse(response);

        Assert.assertEquals(response.statusCode(), 400);
    }

    @Test
    @Story("Невалидный email")
    public void registerInvalidEmailTest() {
        Response response = AuthSteps.register("not-email", "123456");
        AllureUtils.attachResponse(response);

        Assert.assertEquals(response.statusCode(), 400);
    }

    @Test
    @Story("Невалидный refresh токен")
    public void refreshInvalidTokenTest() {
        Response response = AuthSteps.refresh("trash-token");
        AllureUtils.attachResponse(response);

        Assert.assertTrue(response.statusCode() == 400
                || response.statusCode() == 401);
    }

    @Test
    @Story("Невалидный logout")
    public void logoutInvalidTokenTest() {
        Response response = AuthSteps.logout("invalid");
        AllureUtils.attachResponse(response);

        Assert.assertTrue(response.statusCode() == 400
                || response.statusCode() == 401);
    }
}