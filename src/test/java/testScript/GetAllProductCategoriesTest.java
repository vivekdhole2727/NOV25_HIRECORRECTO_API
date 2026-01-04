package testScript;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class GetAllProductCategoriesTest {

    @Test
    public void getProductCategories() {

        Response response = RestAssured.
                given()
                    .baseUri("https://dummyjson.com")
                .when()
                    .get("/products/categories")
                .then()

                     .extract().response();

        System.out.println("Status code : " + response.statusCode());
        System.out.println("Response Body : " + response.asPrettyString());
    }
}
