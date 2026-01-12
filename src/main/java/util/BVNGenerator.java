package util;

import java.util.UUID;

public class BVNGenerator {

    public static String generateBVN() {
        return UUID.randomUUID().toString().replaceAll("-", "").substring(0,11);
    }
}
