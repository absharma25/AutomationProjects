package demo.tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.util.Map;
import org.testng.annotations.Test;

public class BookingApiTest {
    private static final String BASE = "https://restful-booker.herokuapp.com";

    @Test
    public void createBooking() {
        Map<String, Object> body = Map.of(
            "firstname", "Test", "lastname", "User", "totalprice", 100, "depositpaid", true,
            "bookingdates", Map.of("checkin", "2027-01-10", "checkout", "2027-01-12"));
        given().baseUri(BASE).contentType("application/json").accept("application/json").body(body)
            .when().post("/booking")
            .then().statusCode(200)
            .body("bookingid", notNullValue())
            .body("booking.firstname", equalTo("Test"));
    }

    @Test
    public void unknownBookingReturns404() {
        given().baseUri(BASE).when().get("/booking/999999999").then().statusCode(404);
    }
}
