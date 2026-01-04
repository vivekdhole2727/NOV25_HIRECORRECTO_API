package restFullTestScript;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.requestSpecification;

public class UpdateBookingTest {

    @Test
    public void updateABooking() {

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
                .contentType(ContentType.JSON)
                .accept(ContentType.ANY)
                .header("Cookie", "token=" + token)

        .when()
                .body("{\n" +
                        "    \"firstname\" : \"VivekUpdated\",\n" +
                        "    \"lastname\" : \"DholeUpdated\",\n" +
                        "    \"totalprice\" : 3000,\n" +
                        "    \"depositpaid\" : false,\n" +
                        "    \"bookingdates\" : {\n" +
                        "        \"checkin\" : \"2023-11-01\",\n" +
                        "        \"checkout\" : \"2023-11-15\"\n" +
                        "    },\n" +
                        "    \"additionalneeds\" : \"Lunch\"\n" +
                        "}")
                .put("/booking/1")

        .then()
                .extract().response();
                System.out.println("Status Code : " + response.getStatusCode());
                String updateResponse = response.asString();
                System.out.println("Update Response : " + updateResponse);
    }
}
