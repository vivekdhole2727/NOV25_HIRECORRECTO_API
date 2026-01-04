package restFullTestScript;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class CreateTokenTest   {

    @Test
    public void generateToken() {

        Response response = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .header("Content-Type", "application/json")
                .accept("application/json")

        .when()
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .post("/auth")

        .then()
                .extract().response();

                String token = response.jsonPath().get("token");
                System.out.println("Generated Token: " + token);
    }
}
