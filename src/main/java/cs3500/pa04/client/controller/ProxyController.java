package cs3500.pa04.client.controller;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import cs3500.pa04.client.model.AiData;
import cs3500.pa04.client.model.AiPlayer;
import cs3500.pa04.client.model.GameBoard;
import cs3500.pa04.client.model.GameType;
import cs3500.pa04.client.model.Ship;
import cs3500.pa04.client.model.ShipAdapter;
import cs3500.pa04.client.model.ShipType;
import cs3500.pa04.json.Message.EndGameJson;
import cs3500.pa04.json.Message.JoinJson;
import cs3500.pa04.json.Message.JsonUtils;
import cs3500.pa04.json.Message.MessageJson;
import cs3500.pa04.json.Message.ReportDamageJson;
import cs3500.pa04.json.Message.SetupJson;
import cs3500.pa04.json.Message.SuccessfulHitsJson;
import cs3500.pa04.json.Message.TakeShotsJson;
import cs3500.pa04.json.Objects.FleetJson;
import cs3500.pa04.json.Objects.ShipJson;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Represents a proxy controller for the BattleSalvo game
 */
public class ProxyController implements BattleSalvoController {
  private final Socket server;
  private final InputStream in;
  private final OutputStreamWriter out;
  private AiPlayer player;
  private AiData data;
  private final ObjectMapper mapper = new ObjectMapper();

  /**
   * Instantiates a new Proxy controller.
   *
   * @param server the server
   */
  public ProxyController(Socket server) {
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
    this.player = new AiPlayer(this.data);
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
  private MessageJson handleJoin(JsonNode arguments) {
    JoinJson joinJson = new JoinJson("LalCelik", GameType.SINGLE);
    JsonNode jsonResponse = JsonUtils.serializeRecord(joinJson);
    MessageJson clientResponse = new MessageJson("join", jsonResponse);
    return clientResponse;
  }

  /**
   * Parses the given arguments as a Setup message and returns the
   * player's setup response.
   */
  private SetupJson handleSetup(JsonNode arguments) {

    JsonNode widthJson = arguments.get("width");
    int width = mapper.convertValue(widthJson, Integer.class);

    JsonNode heightJson = arguments.get("height");
    int height = mapper.convertValue(heightJson, Integer.class);

    data = new AiData(new GameBoard(height, width, new ArrayList<>()), new ArrayList<>());
    player = new AiPlayer(data);

    JsonNode fleetJsonNode = arguments.get("fleet-spec");
    Map<ShipType, Integer> mapOfFleet = makeFleetMap(fleetJsonNode);
    List<Ship> listShips = player.setup(height, width, mapOfFleet);

    //made a board we can reference (or set)
    data.setShips(listShips);

    FleetJson fleetJson = new FleetJson(shipArray(listShips));

    return null;
  }

  public ShipJson[] shipArray(List<Ship> listShips) {
    ShipJson[] shipArray = new ShipJson[this.data.getBoard().getShips().size()];
    for(int i = 0; i < shipArray.length; i++) {
      Ship s = listShips.get(i);
      ShipAdapter shipAdapter = new ShipAdapter(s);
      ShipJson shipJson = shipAdapter.convertToShipJson();
      shipArray[i] = shipJson;
    }
    return shipArray;
  }


  private Map<ShipType, Integer> makeMap(ArrayList<Integer> nums) {
    Map<ShipType, Integer> map = new HashMap<>();
    map.put(ShipType.CARRIER, nums.get(0));
    map.put(ShipType.BATTLESHIP, nums.get(1));
    map.put(ShipType.DESTROYER, nums.get(2));
    map.put(ShipType.SUBMARINE, nums.get(3));
    return map;
  }

  private Map<ShipType, Integer> makeFleetMap(JsonNode fleetJsonNode) {

    ArrayList<Integer> fleetSizes = new ArrayList<>();
    JsonNode carrierJsonNode = fleetJsonNode.get("CARRIER");
    int carrierJson = mapper.convertValue(carrierJsonNode, Integer.class);
    fleetSizes.add(carrierJson);

    JsonNode battleShipJsonNode = fleetJsonNode.get("BATTLESHIP");
    int battleShipJson = mapper.convertValue(battleShipJsonNode, Integer.class);
    fleetSizes.add(battleShipJson);

    JsonNode destroyerJsonNode = fleetJsonNode.get("DESTROYER");
    int destroyerJson = mapper.convertValue(destroyerJsonNode, Integer.class);
    fleetSizes.add(destroyerJson);

    JsonNode submarineJsonNode = fleetJsonNode.get("SUBMARINE");
    int submarineJson = mapper.convertValue(submarineJsonNode, Integer.class);
    fleetSizes.add(submarineJson);

    return makeMap(fleetSizes);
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