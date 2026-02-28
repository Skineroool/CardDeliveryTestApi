package ru.netology.data;

import com.github.javafaker.Faker;
import lombok.Value;
import lombok.experimental.UtilityClass;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;

@UtilityClass
public class DataGenerator {
    private static final Faker faker = new Faker(new Locale("ru"));
    private static final String[] CITIES = {
            "Москва", "Санкт-Петербург", "Казань", "Екатеринбург",
            "Новосибирск", "Нижний Новгород", "Самара", "Омск"
    };

    @Value
    public static class UserInfo {
        String city;
        String name;
        String phone;
    }

    @Value
    public static class AuthInfo {
        String login;
        String password;
        String status;
    }

    public static String generateCity() {
        return CITIES[new Random().nextInt(CITIES.length)];
    }

    public static String generateDate(int daysToAdd) {
        return LocalDate.now().plusDays(daysToAdd)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
    }

    public static String generateName() {
        return faker.name().lastName() + " " + faker.name().firstName();
    }

    public static String generatePhone() {
        return "+7" + faker.number().digits(10);
    }

    public static UserInfo generateUser(String locale) {
        return new UserInfo(generateCity(), generateName(), generatePhone());
    }

    public static String generateLogin() {
        return faker.name().username().toLowerCase()
                .replace(".", "")
                .replace("_", "")
                .replace("-", "");
    }

    public static String generatePassword() {
        return faker.internet().password(6, 10);
    }

    public static AuthInfo generateActiveUser() {
        return new AuthInfo(generateLogin(), generatePassword(), "active");
    }

    public static AuthInfo generateBlockedUser() {
        return new AuthInfo(generateLogin(), generatePassword(), "blocked");
    }
}