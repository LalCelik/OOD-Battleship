package cs3500.pa04.json.Objects;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Representation of a Coord Json object
 */
public record CoordinatesJson (
    @JsonProperty("coordinates") CoordJson[] coords) {
}
