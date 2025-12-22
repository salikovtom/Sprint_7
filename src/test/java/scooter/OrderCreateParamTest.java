package scooter;

import io.qameta.allure.Description;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.*;

import static org.junit.Assert.assertTrue;

@RunWith(Parameterized.class)
public class OrderCreateParamTest extends BaseTest {

    private final String[] colors;

    public OrderCreateParamTest(String[] colors) {
        this.colors = colors;
    }

    @Parameterized.Parameters(name = "colors={0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                { new String[]{"BLACK"} },
                { new String[]{"GREY"} },
                { new String[]{"BLACK", "GREY"} },
                { null } // цвет не указываем
        });
    }

    @Test
    @Description("Создание заказа: можно указать BLACK/GREY/оба/не указывать цвет, в ответе есть track")
    public void orderCanBeCreatedWithDifferentColors() {
        Map<String, Object> order = new HashMap<>();
        order.put("firstName", "Artem");
        order.put("lastName", "Test");
        order.put("address", "Amsterdam, 1");
        order.put("metroStation", 4);
        order.put("phone", "+79990000000");
        order.put("rentTime", 3);
        order.put("deliveryDate", "2025-12-20");
        order.put("comment", "hello");

        if (colors != null) {
            order.put("color", colors); // RestAssured сериализует в JSON array
        }
        // если colors == null — ключ "color" НЕ добавляем вообще

        int track = Api.createOrder(order)
                .then()
                .statusCode(201)
                .extract()
                .path("track");

        assertTrue(track > 0);
    }
}
