package objectbuilder;

import models.request.JsonPlaceModelRequestPOSTPUT;

public class JsonPlaceObjectBuilderPOSTPUT {

    public static JsonPlaceModelRequestPOSTPUT createBodyForJsonPlacePUTPOST() {
        return JsonPlaceModelRequestPOSTPUT.builder()
                .title("Default title")
                .body("Default body")
                .build();
    }

}