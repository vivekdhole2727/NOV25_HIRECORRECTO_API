package base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.io.File;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.requestSpecification;

public class APIControlActions_Modular {

    protected static String token; // works like a Driver
    private static RequestSpecBuilder requestSpecBuilder;

    private void buildRequestSpecBuilder() {
        if(requestSpecBuilder == null) {
            requestSpecBuilder = new RequestSpecBuilder();
        }
        requestSpecBuilder.log(LogDetail.ALL);
    }

    protected void setToken(String tokenValue) {
        token = tokenValue;
    }

    protected void setHeader(String key, String value) {
        buildRequestSpecBuilder();
        requestSpecBuilder.addHeader(key, value);
    }

    protected void setHeader(Map<String, String> headers) {
        buildRequestSpecBuilder();
        requestSpecBuilder.addHeaders(headers);
    }

    public void setBody(String body) {
        buildRequestSpecBuilder();
        requestSpecBuilder.setBody(body);
    }

    public void setBaseUri(String baseUri) {
        buildRequestSpecBuilder();
        requestSpecBuilder.setBaseUri(baseUri);
    }

    public void setQueryParam(String key, String value) {
        buildRequestSpecBuilder();
        requestSpecBuilder.addQueryParam(key, value);
    }

    public void setQueryParams(Map<String, String> queryParams) {
        buildRequestSpecBuilder();
        requestSpecBuilder.addQueryParams(queryParams);
    }



    public Response executeGetAPI(String endPoint) {
        Response response = given()
                .spec(requestSpecBuilder.build())
                .baseUri(ApplicationConfig.getEnvDetails())
                .when()
                .get(endPoint)
                .then()
                .extract().response();
        requestSpecBuilder = null; // Reset the builder after request execution
        return response;
    }


    public Response executePostAPI(String endPoint) {
        Response response = given()
                .spec(requestSpecBuilder.build())
                .baseUri(ApplicationConfig.getEnvDetails())

                .when()
                .post(endPoint)

                .then()
                .extract().response();
        requestSpecBuilder = null; // Reset the builder after request execution
        return response;
    }

    public Response executePutAPI(String endPoint) {
        Response response = given()
                .spec(requestSpecBuilder.build())
                .baseUri(ApplicationConfig.getEnvDetails())

                .when()
                .put(endPoint)

                .then()
                .extract().response();
        requestSpecBuilder = null; // Reset the builder after request execution
        return response;
    }

    public Response executePatchAPI(String endPoint) {
        Response response = given()
                .spec(requestSpecBuilder.build())
                .baseUri(ApplicationConfig.getEnvDetails())

                .when()
                .patch(endPoint)

                .then()
                .extract().response();
        requestSpecBuilder = null; // Reset the builder after request execution
        return response;
    }

    public Response executeDeleteAPI(String endPoint) {
        Response response = given()
                .spec(requestSpecBuilder.build())
                .baseUri(ApplicationConfig.getEnvDetails())

                .when()
                .delete(endPoint)

                .then()
                .extract().response();
        requestSpecBuilder = null; // Reset the builder after request execution
        return response;
    }

    public void validateResponseSchema(Response response, String filePath) {
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(filePath)));
    }
}