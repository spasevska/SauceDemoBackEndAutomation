package jsonplaceholdertests;

import client.JsonPlaceClient;
import datafactory.JsonPlaceDataFactoryPOSTPUT;
import io.restassured.internal.RestAssuredResponseImpl;
import io.restassured.response.Response;
import models.request.JsonPlaceModelRequestPOSTPUT;
import models.response.JsonPlaceModelResponsePOSTPUT;
import org.junit.Test;

import static objectbuilder.JsonPlaceObjectBuilderPOSTPUT.createBodyForJsonPlacePUTPOST;
import static org.junit.Assert.assertEquals;

public class JsonPlaceHolderTests {

    /* --- Start get all request -----------*/
//    @Test
//    public void getAllPostsTest() {
//        Response getResponse = new JsonPlaceClient()
//                .getAllPosts();
//    }
    /* --- End get all request -----------*/

    /* --- Start post request -------------------------------- */
    @Test
    public void postPostCustomsValuesHealthCheckTest() {
        JsonPlaceModelRequestPOSTPUT requestPOST = new JsonPlaceDataFactoryPOSTPUT(createBodyForJsonPlacePUTPOST())
                .createRequest();

        Response postResponse = new JsonPlaceClient()
                .addPost(requestPOST);

        assertEquals(201, postResponse.statusCode());
    }

    @Test
    public void addPostCustomsValuesTest() {
        //creating request body with default values
        JsonPlaceModelRequestPOSTPUT requestPOST = new JsonPlaceDataFactoryPOSTPUT(createBodyForJsonPlacePUTPOST())
                .setTitle("custom value for title")
                .setBody("custom value for body")
                .createRequest();

        //sending request and receiving responce
        Response postResponce = new JsonPlaceClient()
                .addPost(requestPOST);

        //serialization of an object
        JsonPlaceModelResponsePOSTPUT response = postResponce.body().as(JsonPlaceModelResponsePOSTPUT.class);

        //validation status code
        assertEquals(201, postResponce.statusCode());
        assertEquals("custom value for title", response.getTitle());
        assertEquals("custom value for body", response.getBody());

    }
    /* --- End post request -------------------------------- */

    /* --- Start update/put request -------------------------------- */
    @Test
    public void updatePostDefaultValuesHealthCheckTest() {
        //creating request body with default values
        JsonPlaceModelRequestPOSTPUT requestPUT = new JsonPlaceDataFactoryPOSTPUT(createBodyForJsonPlacePUTPOST())
                .createRequest();

        //sending request and receiving response
        Response putResponse = new JsonPlaceClient()
                .updatePost(requestPUT, "1");

        //validation status code
        assertEquals(200, putResponse.statusCode());
    }

    @Test
    public void updatePostCustomsValuesTest() {
        //creating request body with default values
        JsonPlaceModelRequestPOSTPUT requestPUT = new JsonPlaceDataFactoryPOSTPUT(createBodyForJsonPlacePUTPOST())
                .setTitle("custom value for title")
                .setBody("custom value for body")
                .createRequest();

        //sending request and receiving responce
        Response putResponce = new JsonPlaceClient()
                .updatePost(requestPUT, "1");

        //serialization of an object
        JsonPlaceModelResponsePOSTPUT response = putResponce.body().as(JsonPlaceModelResponsePOSTPUT.class);

        //validation status code
        assertEquals(200, putResponce.statusCode());
        assertEquals("custom value for title", response.getTitle());
        assertEquals("custom value for body", response.getBody());

    }

    /* --- End update/put request -------------------------------- */
}
