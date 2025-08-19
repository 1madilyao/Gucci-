package com.demoqa.data;

import com.github.javafaker.Faker;
import lombok.Getter;

@Getter
public class MockDataService {
    Faker faker = new Faker();

    private String savedPassword;
    private String savedEmail;

    public String generateRandomFirstName() {
        return faker.name().firstName();
    }

    public String generateRandomLastName() {
        return faker.name().lastName();
    }

    public String generateRandomPassword() {
        savedPassword = faker.internet().password();
        return savedPassword;
    }

    public String generateRandomEmail() {
        savedEmail = faker.internet().emailAddress();
        return savedEmail;
    }

    public String generateRandomPhoneNumber() {
        return faker.phoneNumber().cellPhone();
    }

    public String generateRandomCompany() {
        return faker.company().name();
    }

    public String generateRandomAddress() {
        return faker.address().streetAddress();
    }

    public String generateRandomState() {
        return faker.address().state();
    }

    public String generateRandomCity() {
        return faker.address().city();
    }

    public String generateRandomZipcode() {
        return faker.address().zipCode();
    }

    public String generateRandomMobileNumber() {
        return faker.phoneNumber().cellPhone();
    }

    public String generateSubject() {
        return faker.ancient().toString();
    }
}
//package com.demoqa.data;
//
//import com.github.javafaker.Faker;
//
//import java.util.Random;
//
//public class MocDataService {
//    Faker faker = new Faker();
//    Random random = new Random();
//
//    public String generateRandomFirstName() {
//        return faker.name().firstName();
//    }
//
//    public String generateRandomLastName() {
//        return faker.name().lastName();
//    }
//
//    public String generateRandomEmailAddress() {
//        return faker.internet().emailAddress();
//    }
//
//    public String generateRandomNumber() {
//        return "0" + (550 + random.nextInt(5)) + (100 + random.nextInt(800) + "" + (100 + random.nextInt(800)));
//    }
//

    // статичские это константы
    // динамические

