package services;

import base.APIControlActions;
import base.APIControlActions_Modular;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class DeleteBookingServices extends APIControlActions_Modular {
    private final String DELETE_BOOKING_ENDPOINT = "/booking/";

    public Response deleteBooking(int bookingId) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Cookie", "token=" + token);
        setHeader(headers);

        return executeDeleteAPI(DELETE_BOOKING_ENDPOINT + bookingId);
    }

    public Response deleteBooking(String payload) {
        return executeDeleteAPI(DELETE_BOOKING_ENDPOINT);
    }
}


