package services;

import base.APIControlActions;
import base.APIControlActions_Modular;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import entity.CreateBookingFlow.CreateBookingPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utility.DataUtils;
import utility.ObjectToJson;

import java.util.List;

import static io.restassured.RestAssured.given;

public class CreateBookingServices extends APIControlActions_Modular {

    private final String BOOKING_ENDPOINT = "/booking";

    public Response getAllBookings() {
        setHeader("Accept"," application/json");
        return executeGetAPI(BOOKING_ENDPOINT);
    }

    public Response createBooking() throws Exception {
        CreateBookingPayload pojo = CreateBookingPayload.builder()
                .firstname(DataUtils.getRandomFirstName())
                .lastname(DataUtils.getRandomLastName())
                .totalprice(DataUtils.getRandomIntValue())
                .depositpaid(DataUtils.getRandomBooleanValue())
                .bookingdates(CreateBookingPayload.Bookingdates.builder()
                        .checkin(DataUtils.getRandomCheckInDate())
                        .checkout(DataUtils.getRandomCheckOutDate())
                        .build())
                .additionalneeds(DataUtils.getRandomAdditionalNeeds())
                .build();

        String createBookingPayload = ObjectToJson.convertObjectToJson(pojo);
        setHeader("Content-Type", "application/json");
        setBody(createBookingPayload);
        return executePostAPI(BOOKING_ENDPOINT);
    }

    public Response createBooking(String createBookingPayload) {
         return executePostAPI(BOOKING_ENDPOINT);
    }
}