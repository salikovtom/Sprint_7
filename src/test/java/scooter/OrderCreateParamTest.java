package scooter;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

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
                { null }
        });
    }

    @Test
    public void orderCanBeCreatedWithColors() {
        int track = Api.createOrder(colors).then().statusCode(201).extract().path("track");
        assertTrue(track > 0);
    }
}
