package base;

import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class Specs {

    public static RequestSpecification getSpecs() {

        return given().baseUri("https://simple-grocery-store-api.click")
                .contentType(ContentType.JSON)
                .log().all();


    }
}
