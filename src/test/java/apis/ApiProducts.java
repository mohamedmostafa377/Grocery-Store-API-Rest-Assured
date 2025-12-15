package apis;

import base.Specs;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiProducts {

    public static Response getAllProducts() {
         return  given()
                .spec(Specs.getSpecs())
                .when()
                .get("/products")
                .then()
                .log().all()
                .extract().response();
    }

    public static Response getSingleProduct(int productId) {
        return given()
                .spec(Specs.getSpecs())
                .when()
                .get("/products/" + productId)
                .then()
                .log().all()
                .extract().response();
    }



}
