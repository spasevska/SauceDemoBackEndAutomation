package client;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import models.request.JsonPlaceModelRequestPOSTPUT;

import static utils.Configuration.BASE_URL_JSONPLACE;

public class JsonPlaceClient {

    public Response addPost(JsonPlaceModelRequestPOSTPUT requestBody) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .post(BASE_URL_JSONPLACE)
                .thenReturn();
    }

    public Response updatePost(JsonPlaceModelRequestPOSTPUT requestBody, String id) {
        return RestAssured
                .given()
                .contentType(ContentType.JSON)
                .when().log().all()
                .body(requestBody)
                .put(BASE_URL_JSONPLACE + "/" + id)
                .thenReturn();
    }


}
