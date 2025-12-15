package TestCases;
import apis.ApiOrders;
import io.restassured.response.Response;
import models.Carts;
import models.Orders;
import org.testng.annotations.Test;
import steps.StepsCarts;
import steps.StepsOrders;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class TestOrders {

    String token = "7851d534f3731057f3d2dd0bb95ed38eaaf185428cbea9c78221344584a29171";

    @Test(priority = 1)
    public void shouldBeAbleToGetAllOrders() {
        Response response = ApiOrders.getAllOrders(token);
        assertThat(response.statusCode() , equalTo(200));
    }

    @Test(priority = 2)
    public void shouldBeAbleToCreateNewOrder() {
        String cartId = StepsCarts.getCartId();
        int itemId = StepsCarts.getItemId();

        String body = "{\n" +
                "    \"cartId\": \"" + cartId + "\",\n" +
                "    \"customerName\": \"John Doe\"\n" +
                "}";

        Response response = ApiOrders.createOrder(body, token);
        String orderId = response.jsonPath().getString("orderId");
        StepsOrders.setOrderId(orderId);
        assertThat(response.statusCode(), equalTo(201));
    }

    @Test(priority = 3, dependsOnMethods = {"shouldBeAbleToCreateNewOrder"})
    public void shouldBeAbleToGetASingleOrder() {
        String orderId = StepsOrders.getOrderId(); // Replace with a valid order ID
        Response response = ApiOrders.getSingleOrder(orderId, token);
        assertThat(response.statusCode() , equalTo(200));
    }

    @Test(priority = 4, dependsOnMethods = {"shouldBeAbleToCreateNewOrder"})
    public void shouldBeAbleToUpdateAnOrder() {

        String orderId = StepsOrders.getOrderId();
        Orders order = new Orders("Joe Doe");
        Response response = ApiOrders.updateOrder(orderId, order, token);
        assertThat(response.statusCode() , equalTo(204));
    }

    @Test(priority = 5, dependsOnMethods = {"shouldBeAbleToUpdateAnOrder"})
    public void shouldBeAbleToDeleteAnOrder() {
        String orderId =  StepsOrders.getOrderId();
        Response response = ApiOrders.deleteOrder(orderId, token);
        assertThat(response.statusCode() , equalTo(204));
    }

}