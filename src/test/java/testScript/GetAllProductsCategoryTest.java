package testScript;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class GetAllProductsCategoryTest {

    @Test
    public void getProductCategoryList() {

        Response response = RestAssured.
                given()
                    .baseUri("https://dummyjson.com")
                .when()
                    .get("/products/category-list")
                .then()
                    .extract().response();

        System.out.println("Status code : " + response.statusCode());
        System.out.println("Response body : " + response.asPrettyString());
    }
}
