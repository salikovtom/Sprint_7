package scooter;

import org.junit.Test;

import static org.hamcrest.Matchers.*;
import static org.junit.Assert.*;

public class OrdersListTest extends BaseTest {

    @Test
    public void ordersListReturned() {
        Api.getOrdersList()
                .then()
                .statusCode(200)
                .body("orders", notNullValue());
    }
}
