package testScript;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class GetSingleProductTest {


    @Test
   public void getSingleProduct() {

       Response response = RestAssured.
               given()
                    .baseUri("https://dummyjson.com")
               .when()
                    .get("/products/27")
               .then()
                    .extract().response();

       System.out.println("Status code is : " + response.statusCode());
       System.out.println("Response body : " + response.asPrettyString());
    }
}
