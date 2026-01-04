package base;

import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

import java.io.File;

import static io.restassured.RestAssured.given;

public class APIControlActions {

    public static String token; // works like a Driver

    public Response executeGetAPI(String endPoint) {
        return given()
                        .baseUri(ApplicationConfig.getEnvDetails())
                        .header(new Header("Accept", "application/json"))

                .when()
                        .get(endPoint)

                .then()
                        .extract().response();
    }


    public Response executePostAPI(String endPoint, String payload) {
        return given()
                        .baseUri(ApplicationConfig.getEnvDetails())
                        .header(new Header("Content-Type", "application/json"))
                        .header(new Header("Accept", "application/json"))

                .when()
                        .body(payload)
                        .post(endPoint)

                .then()
                        .extract().response();
    }

    public Response executePutAPI(String endPoint, String payload) {
        return given()
                        .baseUri(ApplicationConfig.getEnvDetails())
                        .header(new Header("Content-Type", "application/json"))
                        .header(new Header("Accept", "application/json"))
                        .header(new Header("Cookie", "token=" + token))

                .when()
                        .body(payload)
                        .put(endPoint)

                .then()
                        .extract().response();
    }

    public Response executePatchAPI(String endPoint, String payload) {
        return given()
                        .baseUri(ApplicationConfig.getEnvDetails())
                        .header(new Header("Content-Type", "application/json"))
                        .header(new Header("Accept", "application/json"))
                        .header(new Header("Cookie", "token=" + token))

                .when()
                        .body(payload)
                        .patch(endPoint)

                .then()
                        .extract().response();
    }

    public Response executeDeleteAPI(String endPoint) {
        return given()
                        .baseUri(ApplicationConfig.getEnvDetails())
                        .header(new Header("Accept", "application/json"))
                        .header(new Header("Cookie", "token=" + token))

                .when()
                        .delete(endPoint)

                .then()
                        .extract().response();
    }

    public void validateResponseSchema(Response response, String filePath) {
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(filePath)));
    }
}