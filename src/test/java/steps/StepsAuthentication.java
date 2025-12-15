package steps;

import apis.ApiAuthentication;
import com.github.javafaker.Faker;
import models.Authentication;

public class StepsAuthentication {

    public static Authentication generateRandomUser() {
        Faker faker = new Faker();
        String clientName = faker.name().fullName();
        String clientEmail = faker.internet().emailAddress();
        return new Authentication(clientName, clientEmail);
        //Authentication auth = new Authentication(email, name);
       //return auth;
    }
    public static Authentication getRegisteredUser() {
        Authentication auth = generateRandomUser();
        ApiAuthentication.register(auth);
        return auth;
    }
}
