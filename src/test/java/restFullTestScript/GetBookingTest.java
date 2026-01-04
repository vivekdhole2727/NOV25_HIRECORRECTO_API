package restFullTestScript;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetBookingTest {

    @Test
    public void getBooking() {

        Response response = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .header("Content-Type", "application/json")
                .accept("application/json")

        .when()
                .get("/booking/1")

        .then()
                .extract().response();
                System.out.println("Status Code : " + response.getStatusCode());
                String bookingDetails = response.asString();
                System.out.println("Booking Details : " + bookingDetails);
    }
}
