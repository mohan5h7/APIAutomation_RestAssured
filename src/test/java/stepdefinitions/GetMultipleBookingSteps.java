package stepdefinitions;

import core.ApiContext;
import core.ApiExecutor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import reusablemethods.ApiWorkFlow;
import validation.ResponseValidator;

public class GetMultipleBookingSteps {

	@When("the user gets all bookings")
	public void theUserGetsAllBookings() {

		Response response = ApiExecutor.execute("GET", "booking", "Content-Type", null);

		ApiContext.set("response", response);
	}

	@Then("all bookings should be retrieved successfully")
	public void allBookingsShouldBeRetrievedSuccessfully() {

		ResponseValidator.validateStatusCode(200);

		ResponseValidator.validateResponseTime(4000);

		ResponseValidator.validateResponseNotEmpty();

		ResponseValidator.validateListResponse();

		ResponseValidator.validateListField("bookingid");
	}

	@Given("an invalid booking id is provided for multiple bookings")
	public void anInvalidBookingIdIsProvidedForMultipleBookings() {

		ApiWorkFlow.createInvalidBookingId();
	}

	@Then("the user gets multiple bookings with invalid id")
	public void theUserGetsMultipleBookingsWithInvalidId() {

		Response response = ApiExecutor.executeWithPath("GET", "BookingById", "Content-Type", null);

		ApiContext.set("response", response);
	}

	@Then("the booking should not be found in multiple booking test")
	public void theBookingShouldNotBeFoundInMultipleBookingTest() {

		ResponseValidator.validateStatusCode(404);
	}
}