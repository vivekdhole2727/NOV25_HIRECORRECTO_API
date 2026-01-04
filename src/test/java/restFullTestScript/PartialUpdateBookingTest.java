package restFullTestScript;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PartialUpdateBookingTest {

    @Test
    public void partialUpdateBooking() {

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


        Response response = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("Cookie", "token=" + token)

        .when()
                .body("{\n" +
                        "    \"firstname\" : \"VivekPartialUpdated\",\n" +
                        "    \"lastname\" : \"DholePartialUpdated\"\n" +
                        "}")
                .patch("/booking/1")

        .then()
                .extract().response();
                System.out.println("Status Code : " + response.getStatusCode());
                String partialUpdateResponse = response.asString();
                System.out.println("Partial Update Response : " + partialUpdateResponse);
    }
}
