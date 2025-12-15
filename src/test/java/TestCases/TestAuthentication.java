package TestCases;

import apis.ApiAuthentication;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.Authentication;
import models.Error;
import org.testng.annotations.Test;
import steps.StepsAuthentication;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class TestAuthentication {

    @Test
    public void newRegister() {

        Authentication auth = StepsAuthentication.generateRandomUser();
        Response response = ApiAuthentication.register(auth);
        assertThat(response.statusCode(), equalTo(201));
        assertThat(response.body().asString(), not(containsString("error")));
    }

    @Test
    public void shouldNotBeAbleRegisterWithTheSameEmail() {

        Authentication auth = StepsAuthentication.getRegisteredUser();
        Response response = ApiAuthentication.register(auth);
        Error returnedError = response.body().as(Error.class);
        assertThat(response.statusCode(), equalTo(409));
        assertThat(returnedError.getError(), equalTo("API client already registered. Try a different email."));


    }

}
