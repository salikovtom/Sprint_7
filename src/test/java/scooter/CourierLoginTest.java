package scooter;

import io.qameta.allure.Description;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.Assert.assertTrue;
import static scooter.util.RandomData.random;

public class CourierLoginTest extends BaseTest {

    private String login;
    private String pass;
    private Integer courierIdToDelete;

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

    @Before
    public void setUp() {
        login = random("login");
        pass = random("pass");

        Api.createCourier(courierBody(login, pass, "Artem"))
                .then()
                .statusCode(201);

        courierIdToDelete = Api.loginCourier(loginBody(login, pass))
                .then()
                .statusCode(200)
                .extract()
                .path("id");
    }

    @After
    public void tearDown() {
        if (courierIdToDelete != null) {
            Api.deleteCourier(courierIdToDelete)
                    .then()
                    .statusCode(200);
        }
    }

    @Test
    @Description("Курьер может авторизоваться: успешный запрос возвращает id")
    public void courierCanLogin() {
        int id = Api.loginCourier(loginBody(login, pass))
                .then()
                .statusCode(200)
                .extract()
                .path("id");

        assertTrue(id > 0);
    }

    @Test
    @Description("Система вернёт ошибку, если неверно указать пароль (ожидаем 404)")
    public void loginWithWrongPasswordReturnsError() {
        Api.loginCourier(loginBody(login, "wrong_password"))
                .then()
                .statusCode(404);
    }

    @Test
    @Description("Если не передать обязательное поле password, запрос возвращает ошибку (ожидаем 400)")
    public void loginWithoutPasswordReturnsError() {
        Map<String, Object> body = new HashMap<>();
        body.put("login", login);
        body.put("password", ""); // вместо отсутствия ключа

        Api.loginCourier(body)
                .then()
                .statusCode(400);
    }

    @Test
    @Description("Если авторизоваться под несуществующим пользователем, запрос возвращает ошибку (ожидаем 404)")
    public void loginNonExistingCourierReturnsError() {
        Api.loginCourier(loginBody(random("no_user"), random("no_pass")))
                .then()
                .statusCode(404);
    }
}
