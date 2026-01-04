package testScript;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class LimitAndSkipProductsTest {

    @Test
    public void getLimitAndSkipProducts() {

        Response response =
                            given()
                                    .log().all()
                                     .baseUri("https://dummyjson.com")
                                    .queryParam("limit", 5)
                                    .queryParam("skip", 10)
                                    .queryParam("select", "title,price")

                            .when()
                                    .get("/products")

                            .then()
                                    .extract().response();

        System.out.println("Status code : " + response.statusCode());
        System.out.println("Response Body : " + response.asPrettyString());
        // Implementation for limit and skip products test
    }

    @Test
    public void getSortedProducts() {

        Response response =
                given()
                        .baseUri("https://dummyjson.com")
                        .queryParam("sortBy", "title")
                        .queryParam("order", "asc")
                .when()
                        .get("/products")
                .then()
                        .extract().response();

        System.out.println("Status code : " + response.statusCode());
        System.out.println("Response Body : " + response.asPrettyString());
    }
}
