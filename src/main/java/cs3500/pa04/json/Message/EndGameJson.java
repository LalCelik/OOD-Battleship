package cs3500.pa04.json.Message;

import com.fasterxml.jackson.annotation.JsonProperty;
import cs3500.pa04.client.model.GameResult;
import cs3500.pa04.client.model.GameType;

/**
 * Representation of an EndGame Json message
 */
public record EndGameJson (
    @JsonProperty("result") GameResult result,
    @JsonProperty("reason") String reason

  ){
}