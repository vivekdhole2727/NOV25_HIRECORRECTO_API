package restFullTestScript;

import base.ApplicationConfig;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import constants.FilePaths;
import constants.StatusCode;
import entity.CreateBookingFlow.CreateBookingPayload;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;
import services.CreateBookingServices;
import services.DeleteBookingServices;
import services.GenerateToken;
import services.UpdateBookingServices;
import utility.ObjectToJson;
import utility.PropertyUtil;

import java.util.List;
import static io.restassured.RestAssured.given;

public class AssertionsFrameworkTest {
   PropertyUtil propertyUtil = new PropertyUtil(FilePaths.APP_CONFIG_FILE);

    private String DEFAULT_USERNAME;
    private String DEFAULT_PASSWORD;


    private CreateBookingServices createBookingServices = new CreateBookingServices();
    private UpdateBookingServices updateBookingServices = new UpdateBookingServices();
    private GenerateToken generateToken = new GenerateToken();
    private DeleteBookingServices deleteBookingServices = new DeleteBookingServices();


   @BeforeClass
   public void setUpClass() {
       createBookingServices = new CreateBookingServices();
       updateBookingServices = new UpdateBookingServices();
       generateToken = new GenerateToken();
       deleteBookingServices = new DeleteBookingServices();

       DEFAULT_USERNAME = propertyUtil.getProperty(ApplicationConfig.getEnv()+"API_USERNAME");
       DEFAULT_PASSWORD = propertyUtil.getProperty(ApplicationConfig.getEnv()+"API_PASSWORD");
   }

    @Test
    public void getAllBookings() {
        Response response = createBookingServices.getAllBookings();
        Assert.assertEquals(response.statusCode(), StatusCode.HTTP_OK , "Status code is not as expected");
        System.out.println("Booking IDs : " + response.jsonPath().getString("bookingid"));
        createBookingServices.validateResponseSchema(response, FilePaths.GET_ALL_BOOKINGS_SCHEMA);
    }

    @Test
    public void createNewBooking() throws Exception {
        Response response = createBookingServices.createBooking();
        Assert.assertEquals(response.statusCode(), StatusCode.HTTP_OK , "Status code is not as expected");
        createBookingServices.validateResponseSchema(response, FilePaths.CREATE_BOOKING_SCHEMA);
    }

    @Test
    public void updateABooking() throws Exception {
        generateToken.generateToken();
       int bookingId = createBookingServices.createBooking().jsonPath().getInt("bookingid");
 //      String token = generateToken.generateToken().jsonPath().getString("token");
       Response response = updateBookingServices.updateBooking(bookingId);
       Assert.assertEquals(response.statusCode(), StatusCode.HTTP_OK , "Status code is not as expected");
        updateBookingServices.validateResponseSchema(response, FilePaths.UPDATE_BOOKING_SCHEMA);
    }


    @Test
    public void partialUpdateBooking() throws Exception {
        generateToken.generateToken();


      //  String partialPayload = String.valueOf(CreateBookingPayload.builder().firstname("Vivek").lastname("Dhole").build());
      //  String payload = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(partialPayload);

        String payload = ObjectToJson.convertObjectToJson(CreateBookingPayload.builder().firstname("Vivek").lastname("Dhole").build());


        int bookingId = createBookingServices.createBooking().jsonPath().getInt("bookingid");
 //       String token = generateToken.generateToken().jsonPath().getString("token");
        Response response = updateBookingServices.partialUpdateBooking(payload, bookingId);
        Assert.assertEquals(response.statusCode(), StatusCode.HTTP_OK , "Status code is not as expected");
        updateBookingServices.validateResponseSchema(response, FilePaths.PARTIAL_UPDATE_BOOKING_SCHEMA);
    }


    @Test
    public void deleteBookingTest() throws Exception {
        generateToken.generateToken();
 //       String token = generateToken.generateToken().jsonPath().getString("token");
        int bookingId = createBookingServices.createBooking().jsonPath().getInt("bookingid");
        Response response = deleteBookingServices.deleteBooking(bookingId);
        Assert.assertEquals(response.statusCode(), StatusCode.HTTP_CREATED , "Status code is not as expected");

    }
}
