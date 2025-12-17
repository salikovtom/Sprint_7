package scooter;

import io.restassured.response.Response;
import org.junit.After;
import org.junit.Test;

import java.util.UUID;

import static org.junit.Assert.*;

public class CourierCreateTest extends BaseTest {

    private Integer courierIdToDelete = null;

    private String random(String prefix) {
        return prefix + "_" + UUID.randomUUID();
    }

    @After
    public void cleanUp() {
        if (courierIdToDelete != null) {
            Api.deleteCourier(courierIdToDelete).then().statusCode(200);
        }
    }

    @Test
    public void courierCanBeCreated() {
        String login = random("login");
        String pass = random("pass");
        String name = "Artem";

        Response createResp = Api.createCourier(login, pass, name);
        assertTrue(createResp.asString().contains("\"ok\":true"));
        assertTrue(createResp.statusCode() == 200 || createResp.statusCode() == 201);

        // чтобы удалить — логинимся и получаем id
        Response loginResp = Api.loginCourier(login, pass);
        courierIdToDelete = loginResp.then().statusCode(200).extract().path("id");
        assertNotNull(courierIdToDelete);
    }

    @Test
    public void cannotCreateTwoSameCouriers() {
        String login = random("login");
        String pass = random("pass");
        String name = "Artem";

        Api.createCourier(login, pass, name).then().statusCode(201);

        // получаем id для удаления
        courierIdToDelete = Api.loginCourier(login, pass).then().extract().path("id");

        // повторное создание
        Api.createCourier(login, pass, name).then().statusCode(409);
    }

    @Test
    public void cannotCreateCourierWithoutLogin() {
        String pass = random("pass");
        String name = "Artem";

        // делаем тело с пустым login (как отсутствие обязательного поля)
        Response resp = Api.createCourier("", pass, name);
        resp.then().statusCode(400);
    }
}
