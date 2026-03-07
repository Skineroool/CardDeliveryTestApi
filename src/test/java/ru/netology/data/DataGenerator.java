package ru.netology.data;

import com.github.javafaker.Faker;
import lombok.Value;
import lombok.experimental.UtilityClass;

import java.util.Locale;

@UtilityClass
public class DataGenerator {
    private static final Faker faker = new Faker(new Locale("ru"));

    @Value
    public static class AuthInfo {
        String login;
        String password;
        String status;
    }

    private static String generateLogin() {
        return faker.name().username().toLowerCase()
                .replace(".", "")
                .replace("_", "")
                .replace("-", "");
    }

    private static String generatePassword() {
        return faker.internet().password(6, 10);
    }

    public static AuthInfo generateActiveUser() {
        return new AuthInfo(generateLogin(), generatePassword(), "active");
    }

    public static AuthInfo generateBlockedUser() {
        return new AuthInfo(generateLogin(), generatePassword(), "blocked");
    }

    public static String getInvalidLogin() {
        return "invalidLogin";
    }

    public static String getInvalidPassword() {
        return "invalidPass";
    }
}