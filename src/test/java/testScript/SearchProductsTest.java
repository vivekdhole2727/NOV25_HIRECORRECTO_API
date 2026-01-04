package testScript;

import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class SearchProductsTest {

    @Test
    public void getSearchedProductDetails() {
        String productName = "phone";

        Response response =
                        given()
                                .baseUri("https://dummyjson.com")
                                .queryParam("q", productName)

                        .when()
                                .get("/products/search")

                        .then()
                                .body("products.category", Matchers.hasItems("smartphones", "mobile-accessories"))
                                .body("products.price", Matchers.everyItem(Matchers.lessThan(10000.0f)))
                                .body("products.rating", Matchers.everyItem(Matchers.lessThan(5.0f)))
                                .extract().response();

        System.out.println("Status code : " + response.statusCode());
        System.out.println("Response body : " + response.asPrettyString());

    }
}


