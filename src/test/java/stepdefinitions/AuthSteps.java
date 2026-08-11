package stepdefinitions;

import core.ApiContext;
import core.ApiExecutor;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import pojo.auth.AuthRequest;
import testdata.AuthDataFactory;
import validation.ResponseValidator;

public class AuthSteps {

	@Given("a valid authentication request")
	public void validAuthenticationRequest() {

		AuthRequest request = AuthDataFactory.createAuthRequest();

		ApiContext.set("request", request);
	}

	@When("the user generates the authentication token")
	public void generateAuthenticationToken() {

		AuthRequest request = ApiContext.get("request");

		Response response = ApiExecutor.execute("POST", "Auth", "Content-Type", request);

		ApiContext.set("response", response);
	}

	@Then("the token should be generated successfully")
	public void tokenShouldBeGeneratedSuccessfully() {

		ResponseValidator.validateStatusCode(200);

		ResponseValidator.validateResponseTime(4000);

		ResponseValidator.validateResponseNotEmpty();

		ResponseValidator.validateField("token");
	}

	@Then("the token should be stored")
	public void tokenShouldBeStored() {

		Response response = ApiContext.get("response");

		String token = response.jsonPath().getString("token");

		ApiContext.set("token", token);
	}
}