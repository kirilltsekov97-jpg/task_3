package config;

import java.util.UUID;

public class TestData {

    public static User generateUser() {
        String uniquePart = UUID.randomUUID().toString().substring(0, 6);
        return new User(
                "kirill" + uniquePart + "@mail.ru",
                "password123",
                "Kirill" + uniquePart
        );
    }

    public static String generateShortPassword() {
        return "12345";
    }
}
