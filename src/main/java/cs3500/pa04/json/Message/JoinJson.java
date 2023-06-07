package cs3500.pa04.json.Message;

import com.fasterxml.jackson.annotation.JsonProperty;
import cs3500.pa04.client.model.GameType;

/**
 * Representation of a Join Json message
 */
public record JoinJson (
    // TODO does each argument need to be its own Json object?
    @JsonProperty("name") String username,
    @JsonProperty("game-type") GameType type) {
}
