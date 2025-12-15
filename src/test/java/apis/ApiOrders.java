package apis;
import base.Specs;
import io.restassured.response.Response;
import models.Orders;
import static io.restassured.RestAssured.given;

    public class ApiOrders {

        public static Response getAllOrders(String accessToken) {
            return given()
                    .spec(Specs.getSpecs())
                    .auth().oauth2(accessToken)
                    .when()
                    .get("/orders")
                    .then()
                    .log().all()
                    .extract().response();
        }

        public static Response createOrder(String bodyPayload, String accessToken) {
            return given()
                    .spec(Specs.getSpecs())
                    .auth().oauth2(accessToken)
                    .body(bodyPayload)
                    .when()
                    .post("/orders")
                    .then()
                    .log().all()
                    .extract().response();
        }



        public static Response getSingleOrder(String orderId, String accessToken) {
            return given()
                    .spec(Specs.getSpecs())
                    .auth().oauth2(accessToken)
                    .when()
                    .get("/orders/" + orderId)
                    .then()
                    .log().all()
                    .extract().response();
        }

        public static Response updateOrder(String orderId, Orders orderPayload, String accessToken) {
            return given()
                    .spec(Specs.getSpecs())
                    .auth().oauth2(accessToken)
                    .body(orderPayload)
                    .when()
                    .patch("/orders/" + orderId)
                    .then()
                    .log().all()
                    .extract().response();
        }

        public static Response deleteOrder(String orderId, String accessToken) {
            return given()
                    .spec(Specs.getSpecs())
                    .auth().oauth2(accessToken)
                    .when()
                    .delete("/orders/" + orderId)
                    .then()
                    .log().all()
                    .extract().response();
        }

    }

