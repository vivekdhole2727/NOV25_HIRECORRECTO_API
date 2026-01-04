package restFullTestScript;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;


public class CreateBookingTest {

    @Test
    public void createNewBooking() {

        Response response = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .header("Content-Type", "application/json")
                .accept("application/json")

        .when()
                .body("{\n" +
                        "    \"firstname\" : \"Vivek\",\n" +
                        "    \"lastname\" : \"Dhole\",\n" +
                        "    \"totalprice\" : 2709,\n" +
                        "    \"depositpaid\" : true,\n" +
                        "    \"bookingdates\" : {\n" +
                        "        \"checkin\" : \"2023-10-01\",\n" +
                        "        \"checkout\" : \"2023-10-10\"\n" +
                        "    },\n" +
                        "    \"additionalneeds\" : \"Breakfast\"\n" +
                        "}")
                .post("/booking")

        .then()
                .extract().response();
                System.out.println("Status Code : " + response.getStatusCode());
                String bookingResponse = response.asString();
                System.out.println("Booking Response : " + bookingResponse);
    }
}
