package testScript;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateAProductTest {

    @Test
    public void updateAProductTest() {

        given()
                .baseUri("https://dummyjson.com")
                .header("Content-Type", "application/json")
                .accept("application/json")

        .when()
                .body("{\n" +
                        "  \"price\": 899,\n" +
                        "  \"description\": \"Updated description for iPhone 17 Pro\"\n" +
                        "}")
                .put("/products/129")

        .then()
                .extract().response().prettyPrint();
    }
}
