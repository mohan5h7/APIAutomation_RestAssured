package stepdefinitions;

import core.ApiContext;
import core.ApiExecutor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import reusablemethods.ApiWorkFlow;
import validation.ResponseValidator;

public class GetBookingSteps {

	@Given("an existing booking is available")
	public void anExistingBookingIsAvailable() {

		ApiWorkFlow.createBooking();
	}

	@When("the user gets the booking")
	public void theUserGetsTheBooking() {

		Response response = ApiExecutor.executeWithPath("GET", "BookingById", "Content-Type", null);

		ApiContext.set("response", response);
	}

	@Then("the booking should be retrieved successfully")
	public void theBookingShouldBeRetrievedSuccessfully() {

		ResponseValidator.validateStatusCode(200);

		ResponseValidator.validateResponseTime(4000);

		ResponseValidator.validateResponseNotEmpty();
	}

	@Then("the booking details should match the created booking")
	public void theBookingDetailsShouldMatchTheCreatedBooking() {

		ResponseValidator.validateRequestAndResponse("");
	}

	@Given("an invalid booking id is provided")
	public void anInvalidBookingIdIsProvided() {

		ApiWorkFlow.createInvalidBookingId();
	}

	@When("the user gets the booking with invalid id")
	public void theUserGetsTheBookingWithInvalidId() {

		Response response = ApiExecutor.executeWithPath("GET", "BookingById", "Content-Type", null);

		ApiContext.set("response", response);
	}

	@Then("the booking should not be found")
	public void theBookingShouldNotBeFound() {

		ResponseValidator.validateStatusCode(404);
	}
}