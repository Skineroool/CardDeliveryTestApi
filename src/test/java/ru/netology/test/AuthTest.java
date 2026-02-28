package ru.netology.test;

import org.junit.jupiter.api.*;
import ru.netology.api.ApiClient;
import ru.netology.data.DataGenerator;
import ru.netology.data.RegistrationDto;

import static org.junit.jupiter.api.Assertions.*;

public class AuthTest {

    @BeforeAll
    static void setUpAll() {
        System.out.println("==========================================");
        System.out.println("Убедитесь, что SUT запущен с флагом:");
        System.out.println("java -jar ./artifacts/app-card-delivery.jar -P:profile=test");
        System.out.println("==========================================");
    }

    @Test
    @DisplayName("Должен создавать активного пользователя")
    void shouldCreateActiveUser() {
        DataGenerator.AuthInfo user = DataGenerator.generateActiveUser();
        RegistrationDto userDto = new RegistrationDto(
                user.getLogin(),
                user.getPassword(),
                user.getStatus()
        );

        assertDoesNotThrow(() -> ApiClient.createUser(userDto),
                "Создание активного пользователя должно проходить без исключений");
    }

    @Test
    @DisplayName("Должен создавать заблокированного пользователя")
    void shouldCreateBlockedUser() {
        DataGenerator.AuthInfo user = DataGenerator.generateBlockedUser();
        RegistrationDto userDto = new RegistrationDto(
                user.getLogin(),
                user.getPassword(),
                user.getStatus()
        );

        assertDoesNotThrow(() -> ApiClient.createUser(userDto),
                "Создание заблокированного пользователя должно проходить без исключений");
    }

    @Test
    @DisplayName("Должен перезаписывать существующего пользователя")
    void shouldOverwriteExistingUser() {
        DataGenerator.AuthInfo user = DataGenerator.generateActiveUser();
        RegistrationDto userDto = new RegistrationDto(
                user.getLogin(),
                user.getPassword(),
                user.getStatus()
        );

        // Создаём первый раз
        ApiClient.createUser(userDto);

        // Создаём повторно (должно перезаписать)
        assertDoesNotThrow(() -> ApiClient.createUser(userDto),
                "Перезапись пользователя должна проходить без исключений");
    }
}