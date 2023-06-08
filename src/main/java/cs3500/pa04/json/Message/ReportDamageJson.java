package cs3500.pa04.json.Message;

import com.fasterxml.jackson.annotation.JsonProperty;
import cs3500.pa04.json.Objects.CoordinatesJson;

/**
 * Representation of a ReportDamage Json message
 */
public record ReportDamageJson (
    @JsonProperty("coordinates") CoordinatesJson coords){
}
