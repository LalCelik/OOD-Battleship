package cs3500.pa04.json.Message;

import com.fasterxml.jackson.annotation.JsonProperty;
import cs3500.pa04.json.Objects.CoordinatesJson;

/**
 * Representation of a TakeShots Json message
 */
public record TakeShotsJson (
    @JsonProperty("coordinates") CoordinatesJson coords) {
}
