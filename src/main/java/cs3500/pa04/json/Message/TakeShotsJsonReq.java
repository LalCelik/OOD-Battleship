package cs3500.pa04.json.Message;

import com.fasterxml.jackson.annotation.JsonProperty;
import cs3500.pa04.json.Objects.CoordJson;
import cs3500.pa04.json.Objects.CoordinatesJson;

public record TakeShotsJsonReq(

    @JsonProperty("coordinates") CoordJson[] coords) {
}
