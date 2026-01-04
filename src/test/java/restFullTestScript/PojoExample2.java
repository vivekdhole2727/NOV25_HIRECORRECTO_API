package restFullTestScript;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import entity.CreateBookingFlow.CreateBookingPayload;

import java.sql.SQLOutput;

public class PojoExample2 {


    public static void main(String[] args) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        CreateBookingPayload partialPayload = CreateBookingPayload.builder()
                .firstname("Vivek")
                .additionalneeds("Breakfast")
                .build();

        System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(partialPayload));
    }


    public static void fullPayloadExample () throws JsonProcessingException {
        CreateBookingPayload fullPayload = CreateBookingPayload.builder()
                .firstname("Vivek")
                .lastname("Dhole")
                .totalprice(270)
                .depositpaid(true)
                .additionalneeds("Breakfast")
                .bookingdates(CreateBookingPayload.Bookingdates.builder()
                        .checkin("2024-06-01")
                        .checkout("2024-06-10")
                        .build())
                .build();

        ObjectMapper mapper = new ObjectMapper();
        System.out.println(mapper.writerWithDefaultPrettyPrinter().writeValueAsString(fullPayload));
    }
}

