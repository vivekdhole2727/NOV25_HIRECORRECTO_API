package restFullTestScript;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class MultipleTestCasesBookingTest {

    RequestSpecBuilder specBuilder;
    ResponseSpecBuilder responseSpecBuilder;

    @BeforeClass
    public void setup() {
        specBuilder = new RequestSpecBuilder();
        specBuilder.setBaseUri("https://restful-booker.herokuapp.com");
        specBuilder.setContentType(ContentType.JSON);
        specBuilder.setAccept(ContentType.ANY);

        responseSpecBuilder = new ResponseSpecBuilder();
        responseSpecBuilder.expectStatusCode(Matchers.anyOf(Matchers.equalTo(200), Matchers.equalTo(201)));
        responseSpecBuilder.expectBody(Matchers.notNullValue());
    }


        @Test(priority = 1)
        public Response createNewBooking() {

            Response response = given()
                    .spec(specBuilder.build())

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
                    .spec(responseSpecBuilder.build())
                    .extract().response();
            return response;
        }


    @Test(priority = 2)
    public void updateABooking() {

        int bookingId = createNewBooking().jsonPath().getInt("bookingid");

        String token = given()
                .spec(specBuilder.build())
                .when()
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .post("/auth")
                .then()
                .extract().jsonPath().getString("token");

        Response response = given()
                .spec(specBuilder.build())
                .header("token", token)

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
                .put("/booking/" + bookingId)

                .then()
                .spec(responseSpecBuilder.build())
                .extract().response();

    }


    @Test(priority = 3)
    public void partialUpdateBooking() {

        int bookingId = createNewBooking().jsonPath().getInt("bookingid");

        String token = given()
                .spec(specBuilder.build())
                .when()
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .post("/auth")
                .then()
                .extract().jsonPath().getString("token");

        Response response = given()
                .spec(specBuilder.build())
                .header("token", token)

                .when()
                            .body("{\n" +
                        "    \"firstname\" : \"VivekPartialUpdated\",\n" +
                        "    \"lastname\" : \"DholePartialUpdated\"\n" +
                        "}")
                            .patch("/booking/" + bookingId)
                .then()
                            .spec(responseSpecBuilder.build())
                            .extract().response();

    }


    @Test(priority = 4)
    public void deleteBookingTest() {

        int bookingId = createNewBooking().jsonPath().getInt("bookingid");

        String token = given()
                .spec(specBuilder.build())
                .when()
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .post("/auth")
                .then()
                .extract().jsonPath().getString("token");

        Response response = given()
                .spec(specBuilder.build())
                .header("token", token)

                .when()
                .delete("https://restful-booker.herokuapp.com/booking/" + bookingId)

                .then()
                .spec(responseSpecBuilder.build())
                .extract().response();
    }
}
