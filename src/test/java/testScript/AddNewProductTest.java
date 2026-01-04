package testScript;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class AddNewProductTest {

    @Test
    public void addNewProductTest() {

        Response response = given()
                .baseUri("https://dummyjson.com")
                .header("Content-Type", "application/json")
                .accept("application/json")
        .when()
                .body("{\n" +
                        "  \"title\": \"iPhone 17 Pro\",\n" +
                        "  \"description\": \"The latest iPhone with advanced features\",\n" +
                        "  \"price\": 999,\n" +
                        "  \"brand\": \"Apple\",\n" +
                        "  \"category\": \"smartphones\"\n" +
                        "}")
                .post("/products/add")
        .then()
                .extract().response();

        System.out.println("Status code : " + response.getStatusCode());
        System.out.println("Response body : " + response.asPrettyString());
        // Assertion: verify status code is 200
        Assert.assertEquals(response.getStatusCode(), 201, "Expected HTTP status code 201");
    }
}
