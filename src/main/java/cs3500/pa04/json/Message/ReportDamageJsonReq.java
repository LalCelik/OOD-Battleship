package cs3500.pa04.json.Message;

import com.fasterxml.jackson.annotation.JsonProperty;
import cs3500.pa04.json.Objects.CoordJson;

public record ReportDamageJsonReq(
    @JsonProperty("coordinates") CoordJson[] coords){
}
