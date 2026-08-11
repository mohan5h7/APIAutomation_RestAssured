package stepdefinitions;

import core.ApiContext;
import core.ApiExecutor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import pojo.booking.BookingRequest;
import testdata.BookingDataFactory;
import validation.ResponseValidator;

public class BookingSteps {

	

	@Given("a valid booking request")
	public void validBookingRequest() {

		BookingRequest request = BookingDataFactory.createBookingRequest();

		ApiContext.set("request", request);
	}

	@When("the user creates a booking")
	public void createBooking() {

		BookingRequest request = ApiContext.get("request");

		Response response = ApiExecutor.execute("POST", "Booking", "Content-Type", request);

		ApiContext.set("response", response);
	}

	@Then("the booking should be created successfully")
	public void bookingShouldBeCreatedSuccessfully() {

		ResponseValidator.validateStatusCode(200);

		ResponseValidator.validateResponseTime(4000);

		ResponseValidator.validateResponseNotEmpty();

		ResponseValidator.validateRequestAndResponse("booking");
	}

	@Then("the booking id should be stored")
	public void storeBookingId() {

		ResponseValidator.validateField("bookingid");

		Response response = ApiContext.get("response");

		int bookingId = response.jsonPath().getInt("bookingid");

		ApiContext.set("bookingId", bookingId);
	}

	// Negative scenario

	@Given("an empty booking request is provided")
	public void anEmptyBookingRequestIsProvided() {

		ApiContext.set("request", null);
	}

	@When("the user creates a booking with invalid data")
	public void theUserCreatesABookingWithInvalidData() {

		Response response = ApiExecutor.execute("POST", "booking", "Content-Type", null);

		ApiContext.set("response", response);
	}

	@Then("the booking should not be created")
	public void theBookingShouldNotBeCreated() {

	    ResponseValidator.validateStatusCode(500);	}
}