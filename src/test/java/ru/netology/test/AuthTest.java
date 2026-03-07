package ru.netology.test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.*;
import ru.netology.api.ApiClient;
import ru.netology.data.DataGenerator;
import ru.netology.data.RegistrationDto;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class AuthTest {

    @BeforeAll
    static void setUpAll() {
        Configuration.baseUrl = "http://localhost:9999";
    }

    @BeforeEach
    void openPage() {
        open("/");
    }

    @Test
    @DisplayName("Успешный вход активного пользователя")
    void shouldLoginActiveUser() {
        DataGenerator.AuthInfo user = DataGenerator.generateActiveUser();

        ApiClient.createUser(new RegistrationDto(
                user.getLogin(),
                user.getPassword(),
                user.getStatus()
        ));

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        $("h2").shouldHave(text("Личный кабинет"));
    }

    @Test
    @DisplayName("Ошибка входа заблокированного пользователя")
    void shouldNotLoginBlockedUser() {
        DataGenerator.AuthInfo user = DataGenerator.generateBlockedUser();

        ApiClient.createUser(new RegistrationDto(
                user.getLogin(),
                user.getPassword(),
                user.getStatus()
        ));

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        $("[data-test-id=error-notification]")
                .shouldBe(visible)
                .shouldHave(text("Пользователь заблокирован"));
    }

    @Test
    @DisplayName("Ошибка при неверном логине")
    void shouldNotLoginWithInvalidLogin() {
        DataGenerator.AuthInfo user = DataGenerator.generateActiveUser();

        ApiClient.createUser(new RegistrationDto(
                user.getLogin(),
                user.getPassword(),
                user.getStatus()
        ));

        $("[data-test-id=login] input").setValue(DataGenerator.getInvalidLogin());
        $("[data-test-id=password] input").setValue(user.getPassword());
        $("[data-test-id=action-login]").click();

        $("[data-test-id=error-notification]")
                .shouldBe(visible)
                .shouldHave(text("Неверно указан логин или пароль"));
    }

    @Test
    @DisplayName("Ошибка при неверном пароле")
    void shouldNotLoginWithInvalidPassword() {
        DataGenerator.AuthInfo user = DataGenerator.generateActiveUser();

        ApiClient.createUser(new RegistrationDto(
                user.getLogin(),
                user.getPassword(),
                user.getStatus()
        ));

        $("[data-test-id=login] input").setValue(user.getLogin());
        $("[data-test-id=password] input").setValue(DataGenerator.getInvalidPassword());
        $("[data-test-id=action-login]").click();

        $("[data-test-id=error-notification]")
                .shouldBe(visible)
                .shouldHave(text("Неверно указан логин или пароль"));
    }
}