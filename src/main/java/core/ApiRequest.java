package core;

import java.util.HashMap;
import java.util.Map;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiRequest {

    private String method;
    private String baseUrl;
    private String endpoint;

    private Map<String, String> headers = new HashMap<>();
    private Map<String, String> cookies = new HashMap<>();
    private Map<String, Object> queryParams = new HashMap<>();
    private Map<String, Object> pathParams = new HashMap<>();
    private Map<String, Object> formParams = new HashMap<>();

    private Object body;

    public ApiRequest() {
    }

    // Method
    public String getMethod() {
        return method;
    }

    public void setMethod(String requestMethod) {
        this.method = requestMethod;
    }

    // Base URL
    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String requestBaseUrl) {
        this.baseUrl = requestBaseUrl;
    }

    // Endpoint
    public String getEndpoint() {
        return endpoint;
    }

    public void setEndpoint(String requestEndpoint) {
        this.endpoint = requestEndpoint;
    }

    // Headers
    public Map<String, String> getHeaders() {
        return headers;
    }

    public void setHeaders(Map<String, String> requestHeaders) {
        if (requestHeaders != null) {
            this.headers = requestHeaders;
        }
    }

    // Cookies
    public Map<String, String> getCookies() {
        return cookies;
    }

    public void setCookies(Map<String, String> requestCookies) {
        if (requestCookies != null) {
            this.cookies = requestCookies;
        }
    }

    // Query Parameters
    public Map<String, Object> getQueryParams() {
        return queryParams;
    }

    public void setQueryParams(Map<String, Object> requestQueryParams) {
        if (requestQueryParams != null) {
            this.queryParams = requestQueryParams;
        }
    }

    // Path Parameters
    public Map<String, Object> getPathParams() {
        return pathParams;
    }

    public void setPathParams(Map<String, Object> requestPathParams) {
        if (requestPathParams != null) {
            this.pathParams = requestPathParams;
        }
    }

    // Form Parameters
    public Map<String, Object> getFormParams() {
        return formParams;
    }

    public void setFormParams(Map<String, Object> requestFormParams) {
        if (requestFormParams != null) {
            this.formParams = requestFormParams;
        }
    }

    // Body
    public Object getBody() {
        return body;
    }

    public void setBody(Object requestBody) {
        this.body = requestBody;
    }

    // Build Request
    public RequestSpecification buildRequest() {

        RequestSpecification request = RestAssured.given();

        // Base URL
        if (baseUrl != null && !baseUrl.isEmpty()) {
            request.baseUri(baseUrl);
        }

        // Headers
        if (!headers.isEmpty()) {
            request.headers(headers);
        }

        // Cookies
        if (!cookies.isEmpty()) {
            request.cookies(cookies);
        }

        // Query Parameters
        if (!queryParams.isEmpty()) {
            request.queryParams(queryParams);
        }

        // Path Parameters
        if (!pathParams.isEmpty()) {
            request.pathParams(pathParams);
        }

        // Form Parameters
        if (!formParams.isEmpty()) {
            request.formParams(formParams);
        }

        // Body
        if (body != null) {

            String contentType = headers.get("Content-Type");

            if (contentType == null || contentType.isEmpty()) {
                contentType = ConfigManager.getProperty("Content-Type");
            }

            if (contentType != null && !contentType.isEmpty()) {
                request.contentType(contentType);
            }

            request.body(body);
        }

        return request;
    }

    // Send Request
    public Response sendRequest() {

        RequestSpecification request = buildRequest();

        if (method.equalsIgnoreCase("GET")) {

            return request.get(endpoint);

        } else if (method.equalsIgnoreCase("POST")) {

            return request.post(endpoint);

        } else if (method.equalsIgnoreCase("PUT")) {

            return request.put(endpoint);

        } else if (method.equalsIgnoreCase("PATCH")) {

            return request.patch(endpoint);

        } else if (method.equalsIgnoreCase("DELETE")) {

            return request.delete(endpoint);
        }

        throw new IllegalArgumentException(
                "Unsupported HTTP method: " + method);
    }
}