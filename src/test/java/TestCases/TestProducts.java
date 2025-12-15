package TestCases;

import apis.ApiProducts;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;



public class TestProducts {

    @Test
    public void GetAllProducts() {
        Response response = ApiProducts.getAllProducts();
        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.body().asString(), containsString("Beef Choice Angus Ribeye Steak"));
        assertThat(response.path("[1].id"), equalTo(1709));
    }
    @Test
    public void GetSingleProduct() {
        Response response = ApiProducts.getSingleProduct(1710);
        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.path("name"), equalTo("Angus Steak Burgers"));
        assertThat(response.path("price"), equalTo(23.95f));
        assertThat(response.path("id"), equalTo(1710));

    }

}
