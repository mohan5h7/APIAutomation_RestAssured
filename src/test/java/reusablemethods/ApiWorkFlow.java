package reusablemethods;

import java.util.HashMap;
import java.util.Map;

import core.ApiContext;
import core.ApiExecutor;
import io.restassured.response.Response;
import pojo.auth.AuthRequest;
import pojo.booking.BookingRequest;
import testdata.AuthDataFactory;
import testdata.BookingDataFactory;
import utilities.RandomUtils;

public class ApiWorkFlow {

	private ApiWorkFlow() {
	}

	public static void createBooking() {

		//Create random booking request
		BookingRequest request = BookingDataFactory.createBookingRequest();

		//Create booking
		Response response = ApiExecutor.execute("POST", "Booking", "Content-Type", request);

		//Store request and response
		ApiContext.set("request", request);
		ApiContext.set("response", response);

		//Get booking ID from response
		int bookingId = response.jsonPath().getInt("bookingid");

		ApiContext.set("bookingId", bookingId);

		//Create path parameters
		Map<String, Object> pathParams = new HashMap<>();

		pathParams.put("bookingId", bookingId);

		//Store path parameters
		ApiContext.set("pathParams", pathParams);
	}

	public static void createToken() {

		//Create authentication request
		AuthRequest request = AuthDataFactory.createAuthRequest();

		//Generate token
		Response response = ApiExecutor.execute("POST", "Auth", "Content-Type", request);

		//Get token
		String token = response.jsonPath().getString("token");

		//Store token
		ApiContext.set("token", token);

	}

	public static void createInvalidBookingId() {

		int invalidBookingId = RandomUtils.getRandomNumber(999999, 9999999);

		ApiContext.set("bookingId", invalidBookingId);

		Map<String, Object> pathParams = new HashMap<>();

		pathParams.put("bookingId", invalidBookingId);

		ApiContext.set("pathParams", pathParams);
	}
}