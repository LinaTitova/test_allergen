package auth.server;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class AuthSteps {

    @Step("Регистрация пользователя с email: {email}")
    public static Response register(String email, String password) {
        return AuthApi.register(email, password);
    }

    @Step("Логин пользователя с email: {email}")
    public static Response login(String email, String password) {
        return AuthApi.login(email, password);
    }

    @Step("Обновление токена")
    public static Response refresh(String refreshToken) {
        return AuthApi.refresh(refreshToken);
    }

    @Step("Логаут пользователя")
    public static Response logout(String refreshToken) {
        return AuthApi.logout(refreshToken);
    }
}