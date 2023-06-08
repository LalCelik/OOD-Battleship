package cs3500.pa04.json.Message;

import com.fasterxml.jackson.annotation.JsonProperty;
import cs3500.pa04.json.Objects.FleetJson;

/**
 * Representation of a Setup Json message.
 */
public record SetupJson (
    @JsonProperty("fleet") FleetJson fleet){
}
