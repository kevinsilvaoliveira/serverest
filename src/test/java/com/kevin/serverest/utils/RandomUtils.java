package com.kevin.serverest.utils;

import java.util.UUID;

public class RandomUtils {
    public static String uniqueEmail() {
        String rand = UUID.randomUUID().toString().replace("-", "").substring(0, 8);
        return "qa.user." + rand + "@example.com";
    }

    public static String uniqueName() {
        String rand = UUID.randomUUID().toString().replace("-", "").substring(0, 6);
        return "Usuario QA " + rand;
    }
}