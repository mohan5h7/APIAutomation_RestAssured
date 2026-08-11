package core;

import java.util.Map;



import io.restassured.response.Response;
import reporting.ExtentReportUtil;
import reporting.LoggerUtilies;
import utilities.ApiResources;
import utilities.HeaderManager;

public class ApiExecutor {

	private ApiExecutor() {
	}

	// Normal API
	public static Response execute(String method, String endpoint, String headerName, Object body) {

		Response response = execute(method, endpoint, headerName, body, null, null);

		return response;
	}

	// API with path parameter
	public static Response executeWithPath(String method, String endpoint, String headerName, Object body) {

		Map<String, Object> pathParams = ApiContext.get("pathParams");

		Response response = execute(method, endpoint, headerName, body, pathParams, null);

		return response;
	}

	// API with query parameter
	public static Response executeWithQuery(String method, String endpoint, String headerName, Object body) {

		Map<String, Object> queryParams = ApiContext.get("queryParams");

		Response response = execute(method, endpoint, headerName, body, null, queryParams);

		return response;
	}

	// API with path and query parameters
	public static Response executeWithPathAndQuery(String method, String endpoint, String headerName, Object body) {

		Map<String, Object> pathParams = ApiContext.get("pathParams");

		Map<String, Object> queryParams = ApiContext.get("queryParams");

		Response response = execute(method, endpoint, headerName, body, pathParams, queryParams);

		return response;
	}

	// Common execution
	private static Response execute(String method, String endpoint, String headerName, Object body,
			Map<String, Object> pathParams, Map<String, Object> queryParams) {

		ApiRequest apiRequest = new ApiRequest();

		// Method
		apiRequest.setMethod(method.toUpperCase());

		// Base URL
		apiRequest.setBaseUrl(ConfigManager.getProperty("baseUrl"));

		// Endpoint
		apiRequest.setEndpoint(ApiResources.getEndpoint(endpoint));

		// Headers
		Map<String, String> headers = HeaderManager.getHeaders(headerName);

		// Dynamic headers
		if (headerName != null) {

			// Bearer Token
			if (headerName.contains("Authorization")) {

				headers.put("Authorization", "Bearer " + ApiContext.get("token"));
			}

			// Cookie Token
			if (headerName.contains("Cookie")) {

				headers.put("Cookie", "token=" + ApiContext.get("token"));
			}

			// API Key
			if (headerName.contains("x-api-key")) {

				headers.put("x-api-key", ApiContext.get("apiKey"));
			}
		}

		apiRequest.setHeaders(headers);

		// Request Body
		apiRequest.setBody(body);

		// Path Parameters
		if (pathParams != null) {

			apiRequest.setPathParams(pathParams);
		}

		// Query Parameters
		if (queryParams != null) {

			apiRequest.setQueryParams(queryParams);
		}

		// Request Logs
		LoggerUtilies.info("Base URL : " + apiRequest.getBaseUrl());

		LoggerUtilies.info("Endpoint : " + apiRequest.getEndpoint());

		LoggerUtilies.info("Method : " + apiRequest.getMethod());

		LoggerUtilies.info("Headers : " + apiRequest.getHeaders());

		

		// Extent Report Logs
		ExtentReportUtil.info("Base URL : " + apiRequest.getBaseUrl());

		ExtentReportUtil.info("Endpoint : " + apiRequest.getEndpoint());

		ExtentReportUtil.info("Method : " + apiRequest.getMethod());

		ExtentReportUtil.info("Headers : " + apiRequest.getHeaders());

		

		// Execute API
		Response response = apiRequest.sendRequest();
		
		// Response Logs
		LoggerUtilies.info("Status Code : " + response.getStatusCode());
		LoggerUtilies.info("Response Body : " + response.asPrettyString());

		// Extent Report Logs
		ExtentReportUtil.info("Status Code : " + response.getStatusCode());
		ExtentReportUtil.info("Response Body : " + response.asPrettyString());
		
		return response;
	}
}