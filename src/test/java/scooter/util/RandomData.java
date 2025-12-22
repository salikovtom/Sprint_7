package scooter.util;

import java.util.UUID;

public class RandomData {
    public static String random(String prefix) {
        return prefix + "_" + UUID.randomUUID();
    }
}
