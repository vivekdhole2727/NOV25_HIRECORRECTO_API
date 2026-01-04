package restFullTestScript;

import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class GetBookingIDsTest {

    @Test
    public void getBookingIDs() {

        Response response = given()
                .baseUri("https://restful-booker.herokuapp.com")
                .header("Content-Type", "application/json")
                .accept("application/json")

        .when()
                .get("/booking")

        .then()
                .extract().response();

                List<Integer> bookingIds = response.jsonPath().getList("bookingid");
                System.out.println("Booking IDs : " + bookingIds);
    }
}
