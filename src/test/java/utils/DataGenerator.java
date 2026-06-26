package utils;

import net.datafaker.Faker;

import java.util.Locale;

public class DataGenerator {

    private static final Faker FAKER = new Faker(new Locale("en"));

    public static String randomEmail() {
        return FAKER.internet().emailAddress();
    }

    public static String randomPassword() {
        return FAKER.internet().password(8, 16);
    }

    public static String randomName() {
        return FAKER.name().username();
    }

    public static String randomAdTitle() {
        return FAKER.commerce().productName();
    }

    public static String randomAdDescription() {
        return FAKER.lorem().sentence();
    }

    public static String randomAdPrice() {
        return String.valueOf(FAKER.number().numberBetween(1, 10001));
    }
}
