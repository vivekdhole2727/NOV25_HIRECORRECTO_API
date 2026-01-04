package entity.CreateBookingFlow;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class CreateBookingPayload {
        public String firstname;
        public String lastname;
        public Integer totalprice;
        public Boolean depositpaid;
        public Bookingdates bookingdates;
        public String additionalneeds;


    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Data
    @JsonInclude(JsonInclude.Include.NON_NULL)
        public static class Bookingdates {
                public String checkin;
                public String checkout;
        }
}
