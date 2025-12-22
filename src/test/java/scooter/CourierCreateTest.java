package scooter;

import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static scooter.util.RandomData.random;

public class CourierCreateTest extends BaseTest {

    private Integer courierIdToDelete = null;

    @After
    public void cleanUp() {
        if (courierIdToDelete != null) {
            Api.deleteCourier(courierIdToDelete)
                    .then()
                    .statusCode(anyOf(is(200), is(202)));
        }
    }

    private Map<String, Object> courierBody(String login, String password, String firstName) {
        Map<String, Object> body = new HashMap<>();
        body.put("login", login);
        body.put("password", password);
        body.put("firstName", firstName);
        return body;
    }

    private Map<String, Object> loginBody(String login, String password) {
        Map<String, Object> body = new HashMap<>();
        body.put("login", login);
        body.put("password", password);
        return body;
    }

    @Test
    @Description("Курьера можно создать: успешный запрос возвращает ok=true и корректный статус")
    public void courierCanBeCreated() {
        String login = random("login");
        String pass = random("pass");

        Map<String, Object> courier = courierBody(login, pass, "Artem");

        Api.createCourier(courier)
                .then()
                .statusCode(anyOf(is(200), is(201)))
                .body("ok", is(true));

        courierIdToDelete = Api.loginCourier(loginBody(login, pass))
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        assertNotNull(courierIdToDelete);
        assertTrue(courierIdToDelete > 0);
    }

    @Test
    @Description("Нельзя создать двух одинаковых курьеров: повторная попытка возвращает 409")
    public void cannotCreateTwoSameCourier() {
        String login = random("login");
        String pass = random("pass");
        Map<String, Object> courier = courierBody(login, pass, "Artem");

        Api.createCourier(courier).then().statusCode(201);

        courierIdToDelete = Api.loginCourier(loginBody(login, pass))
                .then().statusCode(200)
                .extract().path("id");

        Api.createCourier(courier)
                .then()
                .statusCode(409);
    }

    @Test
    @Description("Чтобы создать курьера, нужно передать все обязательные поля: без login возвращается 400")
    public void cannotCreateCourierWithoutLogin() {
        // поле login отсутствует полностью
        Map<String, Object> courier = new HashMap<>();
        courier.put("password", random("pass"));
        courier.put("firstName", "Artem");

        Api.createCourier(courier)
                .then()
                .statusCode(400);
    }
}
