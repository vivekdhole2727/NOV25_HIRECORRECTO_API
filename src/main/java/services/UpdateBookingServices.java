package services;

import base.APIControlActions;
import base.APIControlActions_Modular;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import entity.CreateBookingFlow.CreateBookingPayload;
import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.response.Response;
import utility.DataUtils;
import utility.ObjectToJson;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class UpdateBookingServices extends APIControlActions_Modular {

    private final String UPDATE_ENDPOINT = "/booking/";

    public Response updateBooking(int bookingId) throws Exception {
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

        String payload = ObjectToJson.convertObjectToJson(pojo);
        setBody(payload);
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json");
        headers.put("Cookie", "token=" + token);
        setHeader(headers);

        return executePutAPI(UPDATE_ENDPOINT + bookingId);
    }

    public Response partialUpdateBooking(String payload , int bookingId) {
        Map<String, String> headers = new HashMap<>();
        headers.put("Content-Type", "application/json");
        headers.put("Accept", "application/json");
        headers.put("Cookie", "token=" + token);
        setHeader(headers);
        setBody(payload);
        return executePatchAPI(UPDATE_ENDPOINT + bookingId);
    }
}
