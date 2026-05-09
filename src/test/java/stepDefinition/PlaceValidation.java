package stepDefinition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.junit.Assert;
import pojo.AddPlace;
import pojo.Location;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

public class PlaceValidation extends Utils {

    RequestSpecification res;
    ResponseSpecification resp;
    Response response;
    TestDataBuild data = new TestDataBuild();
    static String place_Id;

    @Given("Add place payload with {string} {string} {string}")
    public void add_place_payload_with(String name, String language, String address) throws IOException {
        res = given().spec(requestSpecification())
                .body(data.addPlacePayload(name, language, address));
    }

    @When("user calls {string} with {string} http request")
    public void userCallsWithHttpRequest(String resource, String method) {

        //Constructor will be called with value of resource which you pass
        APIResources resourceAPI = APIResources.valueOf(resource);
        System.out.println(resourceAPI.getResource());
        resp = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType("application/json").build();
        if (method.equalsIgnoreCase("POST")) {
            response = res.when().post(resourceAPI.getResource())
                    .then().spec(resp).extract().response();
        } else if (method.equalsIgnoreCase("GET")) {
            response = res.when().get(resourceAPI.getResource())
                    .then().spec(resp).extract().response();
        }
    }

    @Then("the API call is success with status code {int}")
    public void the_api_call_is_success_with_status_code(Integer int1) {

        assertEquals(200, response.getStatusCode());

    }

    @Then("{string} in response body is {string}")
    public void in_response_body_is(String keyValue, String expectedValue) {
//        String resp = response.asString();
//        JsonPath js = new JsonPath(resp);
        //assertEquals(js.get(keyValue).toString(), expectedValue);

        assertEquals(getJsonPath(response, keyValue), expectedValue);
    }

    @And("verify place_Id created maps to {string} using {string}")
    public void verifyPlace_IdCreatedMapsToUsing(String expectedName, String resource) throws IOException {
        place_Id = getJsonPath(response, "place_id");
        res = given().spec(requestSpecification()).queryParam("place_id", place_Id);
        userCallsWithHttpRequest(resource, "GET");
        String actualName = getJsonPath(response, "name");
        assertEquals(expectedName, actualName);

    }

    @Given("DeletePlace Payload")
    public void deletePlacePayload() throws IOException {
        res = given().spec(requestSpecification())
                .body(data.deletePlacePayload(place_Id));
    }
}
