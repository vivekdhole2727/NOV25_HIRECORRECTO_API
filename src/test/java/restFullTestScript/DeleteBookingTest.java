package restFullTestScript;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteBookingTest {

    String token = given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .accept(ContentType.ANY)
            .when()
            .body("{\n" +
                    "    \"username\" : \"admin\",\n" +
                    "    \"password\" : \"password123\"\n" +
                    "}")
            .post("/auth")
            .then()
            .extract().jsonPath().getString("token");

    @Test
    public void deleteBookingTest() {
        Response response = given()
            .header("Content-Type", "application/json")
            .header("Cookie", "token=" + token)

        .when()
            .delete("https://restful-booker.herokuapp.com/booking/10")

        .then()
                .extract().response();
        System.out.println("Response Status Code: " + response.getStatusCode());
        System.out.println("Response Body: " + response.getBody().asString());
    }
}
