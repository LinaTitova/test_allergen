package config;

import io.qameta.allure.Attachment;
import io.restassured.response.Response;

public class AllureUtils {

    @Attachment(value = "Response body", type = "application/json")
    public static String attachResponse(Response response) {
        return response.asPrettyString();
    }
}