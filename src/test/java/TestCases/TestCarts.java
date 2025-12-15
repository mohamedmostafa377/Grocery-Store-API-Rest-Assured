package TestCases;
import apis.ApiAuthentication;
import apis.ApiCarts;
import io.restassured.response.Response;
import models.Carts;
import org.testng.annotations.Test;
import steps.StepsCarts;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class TestCarts {
    @Test(priority = 1)
    public void CreateNewCart() {

        Response response = ApiCarts.createNewCart();
        StepsCarts.setCartId(response.path("cartId"));
        assertThat(response.statusCode(), equalTo(201));
        assertThat(response.path("created"), equalTo(true));

    }
    @Test(priority = 2, dependsOnMethods = {"CreateNewCart"})
    public void shouldBeAbleToGetCartId() {
        String cartId = StepsCarts.getCartId();
        Response response = ApiCarts.getCardId(cartId);

    }
    @Test(priority = 3, dependsOnMethods = {"shouldBeAbleToGetCartId"})
    public void shouldBeAbleToAddItemToCart() {
        Carts cart = new Carts("4646",3);
        String cartId = StepsCarts.getCartId();
        Response response = ApiCarts.addItemToCart(cart, cartId);
        StepsCarts.setItemId(response.path("itemId"));
        assertThat(response.statusCode(), equalTo(201));

    }
    @Test(priority = 4, dependsOnMethods = {"shouldBeAbleToAddItemToCart"})
    public void shouldBeAbleToGetCartItems() {
        String cartId =StepsCarts.getCartId();
        Response response = ApiCarts.getCartItems(cartId);
        assertThat(response.statusCode(), equalTo(200));
    }
    @Test(priority = 5, dependsOnMethods = {"shouldBeAbleToGetCartItems"})
    public void shouldBeAbleToModifyAnItemInTheCart() {
        String cartId =StepsCarts.getCartId();
        int itemId = StepsCarts.getItemId();
        Carts cart = new Carts(1);
        Response response = ApiCarts.modifyItemInCart(cartId, itemId, cart);
        assertThat(response.statusCode(), equalTo(204));
    }

    @Test(priority = 6, dependsOnMethods = {"shouldBeAbleToModifyAnItemInTheCart"})
    public void shouldBeAbleToReplaceAnItemInTheCart() {
        String cartId = StepsCarts.getCartId();
        int itemId = StepsCarts.getItemId();
        String productId = "4646";
        Carts cart = new Carts("4646", 1);
        Response response = ApiCarts.replaceItemInCart(cartId, itemId, cart);
        assertThat(response.statusCode(), equalTo(204));

    }
    @Test(priority = 7, dependsOnMethods = {"shouldBeAbleToReplaceAnItemInTheCart"})
    public void shouldBeAbleToDeleteAnItem() {
        String cartId = StepsCarts.getCartId();
        int itemId = StepsCarts.getItemId();
       Response response = ApiCarts.deleteItemFromCart(cartId, itemId);
        assertThat(response.statusCode(), equalTo(204));
    }

}
