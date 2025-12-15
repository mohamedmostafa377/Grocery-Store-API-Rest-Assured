package apis;

import base.Specs;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.Authentication;

import static io.restassured.RestAssured.given;

public class ApiAuthentication {

    public static Response register(Authentication auth) {
        return given()
                .spec(Specs.getSpecs())
                .body(auth)
                .when().post("/api-clients")
                .then().log().all()
                .extract().response();

    }


}
