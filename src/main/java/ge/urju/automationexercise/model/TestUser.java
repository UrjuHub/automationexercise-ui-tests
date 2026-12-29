package ge.urju.automationexercise.model;

import java.util.UUID;

public record TestUser(
        String name,
        String email,
        String password,
        String firstName,
        String lastName,
        String company,
        String address,
        String country,
        String state,
        String city,
        String zipcode,
        String mobile) {

    public static TestUser random() {
        String id = UUID.randomUUID().toString().substring(0, 8);
        return new TestUser(
                "QA User " + id,
                "qa.user." + id + "@example.com",
                "Test1234!",
                "Test",
                "User",
                "Test Company",
                "1 Test Street",
                "Canada",
                "Ontario",
                "Toronto",
                "12345",
                "5550000000");
    }
}