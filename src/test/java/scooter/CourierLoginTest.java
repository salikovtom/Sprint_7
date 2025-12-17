package scooter;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.UUID;

import static org.junit.Assert.*;

public class CourierLoginTest extends BaseTest {

    private String login;
    private String pass;
    private Integer courierIdToDelete;

    private String random(String prefix) {
        return prefix + "_" + UUID.randomUUID();
    }

    @Before
    public void createCourierForTests() {
        login = random("login");
        pass = random("pass");

        Api.createCourier(login, pass, "Artem").then().statusCode(201);
        courierIdToDelete = Api.loginCourier(login, pass).then().extract().path("id");
    }

    @After
    public void cleanUp() {
        if (courierIdToDelete != null) {
            Api.deleteCourier(courierIdToDelete).then().statusCode(200);
        }
    }

    @Test
    public void courierCanLogin() {
        int id = Api.loginCourier(login, pass).then().statusCode(200).extract().path("id");
        assertTrue(id > 0);
    }

    @Test
    public void loginWithWrongPasswordReturnsError() {
        Api.loginCourier(login, "wrong").then().statusCode(404);
    }

    @Test
    public void loginWithoutPasswordReturnsError() {
        Api.loginCourier(login, "").then().statusCode(400);
    }

    @Test
    public void loginNonExistingCourierReturnsError() {
        Api.loginCourier(random("no_user"), random("no_pass")).then().statusCode(404);
    }
}
