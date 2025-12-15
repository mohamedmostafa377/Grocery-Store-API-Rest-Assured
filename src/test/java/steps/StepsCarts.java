package steps;

import apis.ApiCarts;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import models.Carts;

public class StepsCarts {

    private static String cartId;
    private static int itemId;

    public static String getCartId() {
        if (cartId == null) {

            System.out.println("Creating new cart for the first time...");
            Response response = ApiCarts.createNewCart();
            StepsCarts.cartId = response.body().path("cartId");
        }
        return  cartId;
    }

    public static void setCartId(String cartId) {
        StepsCarts.cartId = cartId;
    }


    public  static void setItemId(int itemId)
    {
        StepsCarts.itemId = itemId;
    }

    public static int getItemId() {
        if (itemId == 0) {

            String id = getCartId();
            Carts cart = new Carts("4646", 1);
            Response response = ApiCarts.addItemToCart(cart, id);
            itemId = response.body().path("itemId");
        }
        return itemId;
    }

}
