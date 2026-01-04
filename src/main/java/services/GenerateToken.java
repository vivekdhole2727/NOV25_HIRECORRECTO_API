package services;

import base.APIControlActions;
import base.APIControlActions_Modular;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import entity.token.GenerateTokenPayload;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utility.ObjectToJson;

import static io.restassured.RestAssured.given;

public class GenerateToken extends APIControlActions_Modular {
    public void generateToken() throws Exception {

        GenerateTokenPayload tokenPayload = GenerateTokenPayload.builder()
                .username("admin")
                .password("password123")
                .build();

        String payload = ObjectToJson.convertObjectToJson(tokenPayload);
        setHeader("Content-Type", "application/json");
        setBody(payload);
        String AUTH_ENDPOINT = "/auth";
        Response response =  executePostAPI(AUTH_ENDPOINT);
        token = response.jsonPath().getString("token");
    }
}
