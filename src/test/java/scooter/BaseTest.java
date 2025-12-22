package scooter;

import io.restassured.RestAssured;
import org.junit.BeforeClass;
import io.qameta.allure.restassured.AllureRestAssured;

public class BaseTest {

    @BeforeClass
    public static void setup() {
        RestAssured.baseURI = "https://qa-scooter.praktikum-services.ru";

        RestAssured.useRelaxedHTTPSValidation();

        RestAssured.filters(new AllureRestAssured());
    }
}
