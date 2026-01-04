package testScript;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class GetProductsTest {


    @Test
    public void getProducts(){
      //  RestAssured.baseURI = "https://dummyjson.com";

        Response response = RestAssured.
                given()
                .baseUri("https://dummyjson.com")
                 .when()
                    .get("/products")
                .then()
                .extract().response();

        System.out.println("Status code : " + response.statusCode());
        System.out.println("Response body : " + response.asPrettyString());
    }
}
