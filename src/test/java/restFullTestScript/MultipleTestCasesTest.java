package restFullTestScript;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;

public class MultipleTestCasesTest {


    RequestSpecBuilder specBuilder;
    ResponseSpecBuilder responseSpecBuilder;

    @BeforeClass
    public void setup() {
        specBuilder = new RequestSpecBuilder();
        specBuilder.setBaseUri("https://restful-booker.herokuapp.com");
        specBuilder.setContentType(ContentType.JSON);
        specBuilder.setAccept(ContentType.ANY);
        specBuilder.log(LogDetail.ALL);

        responseSpecBuilder = new ResponseSpecBuilder();
        responseSpecBuilder.log(LogDetail.STATUS);
        responseSpecBuilder.log(LogDetail.BODY);
        responseSpecBuilder.expectStatusCode(Matchers.anyOf(Matchers.equalTo(200), Matchers.equalTo(201)));
        responseSpecBuilder.expectBody(Matchers.notNullValue());
    }



    @Test
    public void generateToken() {

        Response response = given()
                .spec(specBuilder.build())

                .when()
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .post("/auth")

                .then()
                .spec(responseSpecBuilder.build())
                .extract().response();

        String token = response.jsonPath().get("token");
        System.out.println("Generated Token: " + token);
    }


    @Test
    public void getBookingIDs() {

        Response response = given()
                .spec(specBuilder.build())

                .when()
                .get("/booking")

                .then()
                .spec(responseSpecBuilder.build())
                .extract().response();

        List<Integer> bookingIds = response.jsonPath().getList("bookingid");
        System.out.println("Booking IDs : " + bookingIds);
    }



    @Test
    public void getBooking() {

        Response response = given()
                .spec(specBuilder.build())

                .when()
                .get("/booking/1")

                .then()
                .spec(responseSpecBuilder.build())
                .extract().response();

        System.out.println("Status Code : " + response.getStatusCode());
        String bookingDetails = response.asString();
        System.out.println("Booking Details : " + bookingDetails);
    }
}
