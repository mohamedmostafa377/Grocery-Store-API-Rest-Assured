package apis;

import base.Specs;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import models.Authentication;
import models.Carts;

import static io.restassured.RestAssured.given;

public class ApiCarts {

    public static Response createNewCart() {
        return given()
                .spec(Specs.getSpecs())
//                .baseUri("https://simple-grocery-store-api.click")
//                .contentType("application/json")
                .when()
                .post("/carts")
                .then()
                .log().all()
                .extract().response();
    }
    public static Response getCardId(String cartId) {
        return given()
                .spec(Specs.getSpecs())
                .when()
                .get("/carts/"+cartId)
                .then()
                .log().all()
                .extract().response();

    }
    public static Response addItemToCart(Carts cart, String cartId) {
        return given()
                .spec(Specs.getSpecs())
                .body(cart)
                .when().post("/carts/"+cartId+"/items")
                .then().log().all()
                .extract().response();

    }
    public static Response getCartItems(String cartId) {
        return given()
                .spec(Specs.getSpecs())
                .when()
                .get("/carts/" + cartId + "/items")
                .then()
                .log().all()
                .extract().response();
    }
    public static Response modifyItemInCart(String cartId, int itemId, Carts cart) {
        return given()
                .spec(Specs.getSpecs())
                .body(cart)
                .when()
                .patch("/carts/" + cartId + "/items/" + itemId)
                .then()
                .log().all()
                .extract().response();
    }
    public static Response replaceItemInCart(String cartId, int itemId, Carts cart) {
        return given()
                .spec(Specs.getSpecs())
                .body(cart)
                .when()
                .put("/carts/" + cartId + "/items/" + itemId)
                .then()
                .log().all()
                .extract().response();
    }
    public static Response deleteItemFromCart(String cartId, int itemId) {
        return given()
                .spec(Specs.getSpecs())
                .when()
                .delete ("/carts/" + cartId + "/items/" + itemId)
                .then()
                .log().all()
                .extract().response();
    }

}
