package scooter;

import io.qameta.allure.Description;
import org.junit.Test;

import static org.hamcrest.Matchers.greaterThan;

public class OrdersListTest extends BaseTest {

    @Test
    @Description("Список заказов возвращается и он не пустой")
    public void ordersListReturnedNotEmpty() {
        Api.getOrdersList()
                .then()
                .statusCode(200)
                .body("orders.size()", greaterThan(0));
    }
}