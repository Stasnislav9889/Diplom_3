package api.helper;

import common.dto.request.UserRequest;
import io.qameta.allure.Step;
import io.restassured.response.Response;
import api.base.ApiBase;

import static io.restassured.RestAssured.given;

public class ApiHelper extends ApiBase {

    public static final String USER_REGISTER = "/auth/register";
    public static final String USER_DATA = "/auth/user";

    @Step("Получение токена при создании пользователя")
    public static Response postCreateUser(UserRequest user) {
        return given()
                .spec(getBaseSpec())
                .body(user)
                .when()
                .post(USER_REGISTER);

    }

    @Step("Удаление пользователя")
    public static Response deleteUser(String accessToken) {
        return given()
                .spec(getBaseSpec())
                .header("Authorization", accessToken)
                .when()
                .delete(USER_DATA);
    }
}
