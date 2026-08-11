package stepdefinitions;

import java.util.HashMap;
import java.util.Map;

import core.ApiContext;
import core.ApiExecutor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import reusablemethods.ApiWorkFlow;
import testdata.PatchBookingDataFactory;
import validation.ResponseValidator;

public class PatchBookingSteps {

	// Positive scenario

	@Given("an existing booking is available for patch")
	public void anExistingBookingIsAvailableForPatch() {

		// Create booking
		ApiWorkFlow.createBooking();

		// Create authentication token
		ApiWorkFlow.createToken();
	}

	@When("the user patches the booking")
	public void theUserPatchesTheBooking() {

		Map<String, String> request = new HashMap<>();

		// Generate additional need
		String additionalNeed = PatchBookingDataFactory.createAdditionalNeed();

		// Update additional needs
		request.put("additionalneeds", additionalNeed);

		// Store expected value
		ApiContext.set("updatedAdditionalNeed", additionalNeed);

		// Execute PATCH
		Response response = ApiExecutor.executeWithPath("PATCH", "BookingById", "Content-Type,Cookie", request);

		ApiContext.set("response", response);
	}

	@Then("the booking should be patched successfully")
	public void theBookingShouldBePatchedSuccessfully() {

		ResponseValidator.validateStatusCode(200);

		ResponseValidator.validateResponseTime(4000);

		ResponseValidator.validateResponseNotEmpty();
	}

	@Then("the booking additional needs should be patched")
	public void bookingAdditionalNeedsShouldBePatched() {

	    Response response = ApiContext.get("response");

	    String actual = response.jsonPath().getString("additionalneeds");

	    String expected = ApiContext.get("updatedAdditionalNeed");

	    if (!actual.equals(expected)) 
	    {
	        throw new AssertionError("Additional needs was not updated");
	    }
	}

	// Negative scenario

	@Given("an invalid booking id is provided for patch")
	public void anInvalidBookingIdIsProvidedForPatch() 
	{

		// Create invalid booking ID
		ApiWorkFlow.createInvalidBookingId();

		// Create authentication token
		ApiWorkFlow.createToken();
	}

	@When("the user patches the booking with invalid id")
	public void theUserPatchesTheBookingWithInvalidId() {

		Map<String, String> request = new HashMap<>();

		String additionalNeed = PatchBookingDataFactory.createAdditionalNeed();

		request.put("additionalneeds", additionalNeed);

		Response response = ApiExecutor.executeWithPath("PATCH", "BookingById", "Content-Type,Cookie", request);

		ApiContext.set("response", response);
	}

	@Then("the booking should not be patched")
	public void theBookingShouldNotBePatched() {

		ResponseValidator.validateStatusCode(405);
	}
}