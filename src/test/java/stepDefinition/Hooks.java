package stepDefinition;


import io.cucumber.java.Before;

import java.io.IOException;

public class Hooks {

    @Before("@DeletePlace")
    public void beforeScenario() throws IOException {
        PlaceValidation m = new PlaceValidation();
        if (PlaceValidation.place_Id == null) {
            m.add_place_payload_with("swapnali", "spanish", "Asia");
            m.userCallsWithHttpRequest("AddPlaceAPI", "POST");
            m.verifyPlace_IdCreatedMapsToUsing("swapnali", "GetPlaceAPI");
        }
    }


}
