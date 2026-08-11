package validation;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertTrue;

import java.util.List;
import java.util.Map;

import org.skyscreamer.jsonassert.JSONAssert;

import com.fasterxml.jackson.databind.ObjectMapper;

import core.ApiContext;
import io.restassured.response.Response;
import reporting.ExtentReportUtil;
import reporting.LoggerUtilies;

public class ResponseValidator {

	private ResponseValidator() {
	}

	// Status Code
	public static void validateStatusCode(int expectedStatusCode) {

		Response response = ApiContext.get("response");

		assertEquals(response.getStatusCode(), expectedStatusCode);

		LoggerUtilies.info("Status Code Validation Passed");

		ExtentReportUtil.pass("Status Code Validation Passed");
	}

	// Response Time
	public static void validateResponseTime(long maxTime) {

		Response response = ApiContext.get("response");

		long actualTime = response.getTime();

		assertTrue(actualTime <= maxTime);

		LoggerUtilies.info("Response Time Validation Passed");

		ExtentReportUtil.pass("Response Time Validation Passed");
	}

	// Response Not Empty
	public static void validateResponseNotEmpty() {

		Response response = ApiContext.get("response");

		String responseBody = response.asString();

		assertFalse(responseBody.isEmpty());

		LoggerUtilies.info("Response Body Validation Passed");

		ExtentReportUtil.pass("Response Body Validation Passed");
	}

	// Header Validation
	public static void validateHeader(String headerName, String expectedValue) {

		Response response = ApiContext.get("response");

		assertEquals(response.getHeader(headerName), expectedValue);

		LoggerUtilies.info(headerName + " Header Validation Passed");

		ExtentReportUtil.pass(headerName + " Header Validation Passed");
	}

	// Content Type Validation
	public static void validateContentType(String expectedContentType) {

		Response response = ApiContext.get("response");

		assertTrue(response.getContentType().contains(expectedContentType));

		LoggerUtilies.info("Content Type Validation Passed");

		ExtentReportUtil.pass("Content Type Validation Passed");
	}

	// Request vs Response Validation
	public static void validateRequestAndResponse(String jsonKey) {

		try {

			Object expected = ApiContext.get("request");

			Response response = ApiContext.get("response");

			Object actual;

			ObjectMapper mapper = new ObjectMapper();

			if (jsonKey == null || jsonKey.isEmpty()) 
			{

				actual = mapper.readValue(response.asString(), Object.class);

			} 
			else
			{

				actual = response.jsonPath().get(jsonKey);
			}

			String expectedJson = mapper.writeValueAsString(expected);

			String actualJson = mapper.writeValueAsString(actual);

			JSONAssert.assertEquals(expectedJson, actualJson, false);
			

			LoggerUtilies.info("Request and Response Validation Passed");

			ExtentReportUtil.pass("Request and Response Validation Passed");

		} 
		catch (Exception e)
		
		{

			LoggerUtilies.error("Request and Response Validation Failed");

			ExtentReportUtil.fail("Request and Response Validation Failed");

			throw new RuntimeException(e);
		}
	}

	// Single Field Validation
	public static void validateField(String jsonKey) {

		Response response = ApiContext.get("response");

		assertNotNull(response.jsonPath().get(jsonKey));

		LoggerUtilies.info(jsonKey + " Validation Passed");

		ExtentReportUtil.pass(jsonKey + " Validation Passed");
	}

	// List Response Validation
	public static void validateListResponse() {

		Response response = ApiContext.get("response");

		List<Object> list = response.jsonPath().getList("$");

		assertNotNull(list);

		assertFalse(list.isEmpty());

		LoggerUtilies.info("List Response Validation Passed");

		ExtentReportUtil.pass("List Response Validation Passed");
	}

	// List Field Validation
	public static void validateListField(String fieldName) {

		Response response = ApiContext.get("response");

		List<Map<String, Object>> list = response.jsonPath().getList("$");

		assertNotNull(list);

		assertFalse(list.isEmpty());

		for (Map<String, Object> item : list) 
		{

			assertTrue(item.containsKey(fieldName), fieldName + " is missing in response");
		}

		LoggerUtilies.info(fieldName + " List Validation Passed");

		ExtentReportUtil.pass(fieldName + " List Validation Passed");
	}
}