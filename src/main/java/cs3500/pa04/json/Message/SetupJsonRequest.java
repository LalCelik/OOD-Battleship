package cs3500.pa04.json.Message;

import com.fasterxml.jackson.annotation.JsonProperty;
import cs3500.pa04.client.model.ShipType;
import cs3500.pa04.json.Objects.FleetJson;
import java.util.Map;

public record SetupJsonRequest(
    @JsonProperty("height") int height,
    @JsonProperty("width") int width,
    @JsonProperty("fleet-spec") Map<ShipType, Integer> fleetSpec){
}
