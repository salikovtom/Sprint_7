package scooter;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class Api {

    // courier
    public static Response createCourier(String login, String password, String firstName) {
        String body = "{"
                + "\"login\":\"" + login + "\","
                + "\"password\":\"" + password + "\","
                + "\"firstName\":\"" + firstName + "\""
                + "}";

        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/v1/courier");
    }

    public static Response loginCourier(String login, String password) {
        String body = "{"
                + "\"login\":\"" + login + "\","
                + "\"password\":\"" + password + "\""
                + "}";

        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/v1/courier/login");
    }

    public static Response deleteCourier(int id) {
        return given()
                .when()
                .delete("/api/v1/courier/" + id);
    }

    // orders
    public static Response createOrder(String[] colors) {
        String colorJson = "";
        if (colors == null) {
            colorJson = "null";
        } else {
            // ["BLACK","GREY"]
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (int i = 0; i < colors.length; i++) {
                sb.append("\"").append(colors[i]).append("\"");
                if (i < colors.length - 1) sb.append(",");
            }
            sb.append("]");
            colorJson = sb.toString();
        }

        String body = "{"
                + "\"firstName\":\"Artem\","
                + "\"lastName\":\"Test\","
                + "\"address\":\"Amsterdam, 1\","
                + "\"metroStation\":4,"
                + "\"phone\":\"+79990000000\","
                + "\"rentTime\":3,"
                + "\"deliveryDate\":\"2025-12-20\","
                + "\"comment\":\"hello\","
                + "\"color\":" + colorJson
                + "}";

        return given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/v1/orders");
    }

    public static Response getOrdersList() {
        return given()
                .when()
                .get("/api/v1/orders");
    }
}
