package cs3500.pa04.json.Message;

import com.fasterxml.jackson.annotation.JsonProperty;
import cs3500.pa04.client.model.Coord;
import cs3500.pa04.json.Objects.CoordJson;
import cs3500.pa04.json.Objects.CoordinatesJson;

public record ReportDamageJsonReq(
    @JsonProperty("coordinates") CoordJson[] coords){
}
