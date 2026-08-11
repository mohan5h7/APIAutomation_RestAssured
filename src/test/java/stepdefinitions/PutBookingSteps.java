package stepdefinitions;

import core.ApiContext;
import core.ApiExecutor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import pojo.booking.BookingRequest;
import reusablemethods.ApiWorkFlow;
import testdata.PutBookingDataFactory;
import validation.ResponseValidator;
import testdata.BookingDataFactory;

public class PutBookingSteps {

	

	@Given("an existing booking is available for update")
	public void anExistingBookingIsAvailableForUpdate() {

		// Create booking
		ApiWorkFlow.createBooking();

		// Create authentication token
		ApiWorkFlow.createToken();
	}

	@When("the user updates the booking")
	public void theUserUpdatesTheBooking() {

		BookingRequest request = ApiContext.get("request");

		// Generate random additional need
		String additionalNeed = PutBookingDataFactory.createAdditionalNeed();

		// Update additional needs
		request.setAdditionalneeds(additionalNeed);

		// Store expected value
		ApiContext.set("updatedAdditionalNeed", additionalNeed);

		// Execute PUT
		Response response = ApiExecutor.executeWithPath("PUT", "BookingById", "Content-Type,Cookie", request);

		ApiContext.set("response", response);
	}

	@Then("the booking should be updated successfully")
	public void theBookingShouldBeUpdatedSuccessfully() {

		ResponseValidator.validateStatusCode(200);

		ResponseValidator.validateResponseTime(4000);

		ResponseValidator.validateResponseNotEmpty();
	}

	@Then("the booking additional needs should be updated")
	public void theBookingAdditionalNeedsShouldBeUpdated() {

	    Response response = ApiContext.get("response");

	    String actual = response.jsonPath().getString("additionalneeds");

	    String expected = ApiContext.get("updatedAdditionalNeed");

	    if (!actual.equals(expected)) 
	    {
	        throw new AssertionError("Additional needs was not updated");
	    }
	}

	// Negative scenario

	@Given("an invalid booking id is provided for update")
	public void anInvalidBookingIdIsProvidedForUpdate() {

		// Create invalid booking ID
		ApiWorkFlow.createInvalidBookingId();

		// Create authentication token
		ApiWorkFlow.createToken();
	}

	@When("the user updates the booking with invalid id")
	public void theUserUpdatesTheBookingWithInvalidId() {

		BookingRequest request = BookingDataFactory.createBookingRequest();

		Response response = ApiExecutor.executeWithPath("PUT", "BookingById", "Content-Type,Cookie", request);

		ApiContext.set("response", response);
	}

	@Then("the booking should not be updated")
	public void theBookingShouldNotBeUpdated() {

		ResponseValidator.validateStatusCode(405);
	}
}