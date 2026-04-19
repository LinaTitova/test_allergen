package auth.server;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthApi {

    public static Response register(String email, String password) {
        return given()
                .contentType("application/json")
                .body("""
                        {
                          "email": "%s",
                          "password": "%s"
                        }
                        """.formatted(email, password))
                .post("/auth/register")
                .then().extract().response();
    }

    public static Response login(String email, String password) {
        return given()
                .contentType("application/json")
                .body("""
                        {
                          "email": "%s",
                          "password": "%s"
                        }
                        """.formatted(email, password))
                .post("/auth/login")
                .then().extract().response();
    }

    public static Response refresh(String refreshToken) {
        return given()
                .contentType("application/json")
                .body("""
                        {
                          "refreshToken": "%s"
                        }
                        """.formatted(refreshToken))
                .post("/auth/refresh")
                .then().extract().response();
    }

    public static Response logout(String refreshToken) {
        return given()
                .contentType("application/json")
                .body("""
                        {
                          "refreshToken": "%s"
                        }
                        """.formatted(refreshToken))
                .post("/auth/logout")
                .then().extract().response();
    }
}