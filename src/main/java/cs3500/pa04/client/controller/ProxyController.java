package cs3500.pa04.client.controller;

import com.fasterxml.jackson.core.JsonParser;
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
import java.io.OutputStreamWriter;
import java.net.Socket;


/**
 * Represents a proxy controller for the BattleSalvo game
 */
public class ProxyController implements BattleSalvoController {
  private final Socket server;
  private final InputStream in;
  private final OutputStreamWriter out;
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
      this.out = new OutputStreamWriter(server.getOutputStream());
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
    try {
      JsonParser parser = this.mapper.getFactory().createParser(this.in);

      while (!this.server.isClosed()) {
        MessageJson message = parser.readValueAs(MessageJson.class);
        delegateMessage(message);
      }
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Determines the request the server has sent and delegates to
   * the corresponding method with the message arguments
   */
  private void delegateMessage(MessageJson message) {
    String name = message.messageName();
    JsonNode arguments = message.arguments();

    try {
      if (name.equals("join")) {
        out.write(this.handleJoin(arguments).toString());
      } else if (name.equals("setup")) {
        out.write(this.handleSetup(arguments).toString());
      } else if (name.equals("take-shots")) {
        out.write(this.handleTakeShots(arguments).toString());
      } else if (name.equals("report-damage")) {
        out.write(this.handleReportDamage(arguments).toString());
      } else if (name.equals("successful-hits")) {
        out.write(this.handleSuccess(arguments).toString());
      } else if (name.equals("end-game")) {
        out.write(this.handleEndGame(arguments).toString());
      } else {
        throw new IllegalStateException("Invalid message name");
      }
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Determines the request the server has sent and delegates to
   * the corresponding method with the message arguments
   */
  private JoinJson handleJoin(JsonNode arguments) {
    return null;
  }

  /**
   * Parses the given arguments as a Setup message and returns the
   * player's setup response.
   */
  private SetupJson handleSetup(JsonNode arguments) {
    return null;
  }

  /**
   * Parses the given arguments as a TakeShots message and returns the
   * player's TakeShots response.
   */
  private TakeShotsJson handleTakeShots(JsonNode arguments) {
    return null;
  }

  /**
   * Parses the given arguments as a ReportDamage message and returns the
   * player's ReportDamage response.
   */
  private ReportDamageJson handleReportDamage(JsonNode arguments) {
    return null;
  }

  /**
   * Parses the given arguments as a SuccessfulHits message and returns the
   * player's SuccessfulHits response.
   */
  private SuccessfulHitsJson handleSuccess(JsonNode arguments) {
    return null;
  }

  /**
   * Parses the given arguments as an Endgame message and returns the
   * player's EndGame response.
   */
  private EndGameJson handleEndGame(JsonNode arguments) {
    return null;
  }
}