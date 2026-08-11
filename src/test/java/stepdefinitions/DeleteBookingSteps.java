package stepdefinitions;

import core.ApiContext;
import core.ApiExecutor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import reusablemethods.ApiWorkFlow;
import validation.ResponseValidator;

public class DeleteBookingSteps {

	// Positive scenario

	@Given("an existing booking is available for deletion")
	public void anExistingBookingIsAvailableForDeletion() {

		// Create booking
		ApiWorkFlow.createBooking();

		// Create authentication token
		ApiWorkFlow.createToken();
	}

	@When("the user deletes the booking")
	public void theUserDeletesTheBooking() {

		// Execute DELETE
		Response response = ApiExecutor.executeWithPath("DELETE", "BookingById", "Content-Type,Cookie", null);

		ApiContext.set("response", response);
	}

	@Then("the booking should be deleted successfully")
	public void theBookingShouldBeDeletedSuccessfully() {

		ResponseValidator.validateStatusCode(201);

		ResponseValidator.validateResponseTime(4000);
	}

	// Negative scenario

	@Given("an invalid booking id is provided for deletion")
	public void anInvalidBookingIdIsProvidedForDeletion() {

		// Create invalid booking ID
		ApiWorkFlow.createInvalidBookingId();

		// Create authentication token
		ApiWorkFlow.createToken();
	}

	@When("the user deletes the booking with invalid id")
	public void theUserDeletesTheBookingWithInvalidId() {

		// Execute DELETE
		Response response = ApiExecutor.executeWithPath("DELETE", "BookingById", "Content-Type,Cookie", null);

		ApiContext.set("response", response);
	}

	@Then("the booking should not be deleted")
	public void theBookingShouldNotBeDeleted() {

		ResponseValidator.validateStatusCode(405);	}
}