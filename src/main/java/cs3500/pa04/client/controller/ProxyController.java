package cs3500.pa04.client.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import cs3500.pa04.client.model.AiPlayer;
import cs3500.pa04.json.Message.EndGameJson;
import cs3500.pa04.json.Message.JoinJson;
import cs3500.pa04.json.Message.MessageJson;
import cs3500.pa04.json.Message.ReportDamageJson;
import cs3500.pa04.json.Message.SetupJson;
import cs3500.pa04.json.Message.SuccessfulHitsJson;
import cs3500.pa04.json.Message.TakeShotsJson;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.Socket;


/**
 * Represents a proxy controller for the BattleSalvo game
 */
public class ProxyController implements BattleSalvoController {
  private final Socket server;
  private final InputStream in;
  private final PrintStream out;
  private final AiPlayer player;
  private final ObjectMapper mapper = new ObjectMapper();

  /**
   * Instantiates a new Proxy controller.
   *
   * @param server the server
   * @param player the AI player
   */
  public ProxyController(Socket server, AiPlayer player) {
    this.server = server;
    try {
      this.in = server.getInputStream();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    try {
      this.out = new PrintStream(server.getOutputStream());
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    this.player = player;
  }

  /**
   * Play the BattleSalvo game.
   */
  @Override
  public void play() {
  }

  /**
   * Determines the request the server has sent and delegates to
   * the corresponding method with the message arguments
   */
  private void delegateMessage(MessageJson message) {

  }

  /**
   * Determines the request the server has sent and delegates to
   * the corresponding method with the message arguments
   */
  private JoinJson handleJoin(JsonNode arguments) {

  }

  /**
   * Parses the given arguments as a Setup message and returns the
   * player's setup response.
   */
  private SetupJson handleSetup(JsonNode arguments) {

  }

  /**
   * Parses the given arguments as a TakeShots message and returns the
   * player's TakeShots response.
   */
  private TakeShotsJson handleTakeShots(JsonNode arguments) {

  }

  /**
   * Parses the given arguments as a ReportDamage message and returns the
   * player's ReportDamage response.
   */
  private ReportDamageJson handleReportDamage(JsonNode arguments) {

  }

  /**
   * Parses the given arguments as a SuccessfulHits message and returns the
   * player's SuccessfulHits response.
   */
  private SuccessfulHitsJson handleSuccess(JsonNode arguments) {

  }

  /**
   * Parses the given arguments as an Endgame message and returns the
   * player's EndGame response.
   */
  private EndGameJson handleEndgame(JsonNode arguments) {

  }
}