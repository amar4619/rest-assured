package com.learning.utils;

import java.util.Map;

import com.learning.reporting.ExtentReportManager;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;

public class RestUtils {

    private static RequestSpecification getRequestSpecification(String endPoint, String requestpaylod, Map<String, String> headers){

        return RestAssured.given()
                .baseUri(endPoint)
                .contentType(ContentType.JSON)
                .body(requestpaylod)
                .headers(headers);
    }

        private static void printRequestLogInReport(RequestSpecification requestSpecification) {
        QueryableRequestSpecification queryableRequestSpecification = SpecificationQuerier.query(requestSpecification);
        ExtentReportManager.logInfoDetails("Endpoint is " + queryableRequestSpecification.getBaseUri());
        ExtentReportManager.logInfoDetails("Method is " + queryableRequestSpecification.getMethod());
        ExtentReportManager.logInfoDetails("Headers are ");
        ExtentReportManager.logHeaders(queryableRequestSpecification.getHeaders().asList());
        ExtentReportManager.logInfoDetails("Request body is ");
        ExtentReportManager.logJson(queryableRequestSpecification.getBody());
    }

    private static void printResponseLogInReport(Response response) {
        ExtentReportManager.logInfoDetails("Response status is " + response.getStatusCode());
        ExtentReportManager.logInfoDetails("Response Headers are ");
        ExtentReportManager.logHeaders(response.getHeaders().asList());
        ExtentReportManager.logInfoDetails("Response body is ");
        ExtentReportManager.logJson(response.getBody().prettyPrint());
    }

    public static Response performPost(String endPoint, String requestpaylod, Map<String, String> headers) {
     RequestSpecification requestSpecification = getRequestSpecification(endPoint, requestpaylod, headers);
        Response response =  requestSpecification.post();
        // printRequestLogInReport(requestSpecification);
        // printResponseLogInReport(response);
        //response.getBody().asString()
        return response;
    }

}
