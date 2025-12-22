package scooter;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class Api {

    @Step("Создать курьера")
    public static Response createCourier(Map<String, Object> body) {
        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/v1/courier");
    }

    @Step("Логин курьера")
    public static Response loginCourier(Map<String, Object> body) {
        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/v1/courier/login");
    }

    @Step("Удалить курьера id={id}")
    public static Response deleteCourier(int id) {
        return given()
                .when()
                .delete("/api/v1/courier/" + id);
    }

    @Step("Создать заказ")
    public static Response createOrder(Map<String, Object> body) {
        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/v1/orders");
    }

    @Step("Получить список заказов")
    public static Response getOrdersList() {
        return given()
                .when()
                .get("/api/v1/orders");
    }
}
