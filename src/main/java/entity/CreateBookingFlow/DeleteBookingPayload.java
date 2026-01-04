package entity.CreateBookingFlow;

public class DeleteBookingPayload {
    public String firstname;
    public String lastname;
    public int totalprice;
    public boolean depositpaid;
    public UpdateBookingPayload.Bookingdates bookingdates;
    public String additionalneeds;

    public static class Bookingdates {
        public String checkin;
        public String checkout;
    }
}
