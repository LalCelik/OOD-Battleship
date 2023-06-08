package cs3500.pa04.client.controller;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import cs3500.pa04.client.model.AiData;
import cs3500.pa04.client.model.AiPlayer;
import cs3500.pa04.client.model.Coord;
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
import cs3500.pa04.json.Objects.CoordJson;
import cs3500.pa04.json.Objects.CoordinatesJson;
import cs3500.pa04.json.Objects.FleetJson;
import cs3500.pa04.json.Objects.ShipJson;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a proxy controller for the BattleSalvo game
 */
public class ProxyController implements BattleSalvoController {
  private final Socket server;
  private final InputStream in;
  private final PrintStream out;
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
      this.out = new PrintStream(server.getOutputStream());
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Play the BattleSalvo game.
   */
  @Override
  public void play() {
    try {
      JsonParser parser = this.mapper.getFactory().createParser(this.in);

      //this is wrong
      //check is the server is sending a message
      while (!this.server.isClosed()) {
//        System.out.println(parser.readValueAs(Object.class).toString());
        MessageJson message = parser.readValueAs(MessageJson.class);
        String str = delegateMessage(message);
        if(str.equals("end-game")) {
          break;
        }
      }
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Determines the request the server has sent and delegates to
   * the corresponding method with the message arguments
   */
  private String delegateMessage(MessageJson message) {
    String name = message.messageName();
    JsonNode arguments = message.arguments();

    System.out.println(name);
    //doesn't grab arguments correctly

    //JsonNode widthJson = arguments.get("width");
    //String nameString = mapper.convertValue(widthJson, Integer.class);

    if (name.equals("join")) {
      this.handleJoin(arguments);
    } else if (name.equals("setup")) {
      this.handleSetup(arguments);
    } else if (name.equals("take-shots")) {
      this.handleTakeShots(arguments);
    } else if (name.equals("report-damage")) {
      this.handleReportDamage(arguments);
    } else if (name.equals("successful-hits")) {
      this.handleSuccess(arguments);
    } else if (name.equals("end-game")) {
      this.handleEndGame(arguments);
    } else {
      throw new IllegalStateException("Invalid message name");
    }
    return name;
  }

  /**
   * Determines the request the server has sent and delegates to
   * the corresponding method with the message arguments
   */
  private void handleJoin(JsonNode arguments) {
    //okay if this is hard coded
    JoinJson joinJson = new JoinJson("LalCelik", GameType.SINGLE);
    JsonNode jsonResponse = JsonUtils.serializeRecord(joinJson);

    MessageJson message = new MessageJson("join", jsonResponse);
    JsonNode jsonMessage = JsonUtils.serializeRecord(message);
    this.out.println(jsonMessage);
  }

  /**
   * Parses the given arguments as a Setup message and returns the
   * player's setup response.
   */
  //ends game after setup
  private void handleSetup(JsonNode arguments) {

    JsonNode widthJson = arguments.get("width");
    int width = mapper.convertValue(widthJson, Integer.class);
    System.out.println("width of json: " + width);

    JsonNode heightJson = arguments.get("height");
    int height = mapper.convertValue(heightJson, Integer.class);
    System.out.println("height of json: " + height);

    data = new AiData(new GameBoard(height, width, new ArrayList<>()), new ArrayList<>());
    player = new AiPlayer(data);

    JsonNode fleetJsonNode = arguments.get("fleet-spec");
    //changed to make fleet map 2
    Map<ShipType, Integer> mapOfFleet = makeFleetMap2(fleetJsonNode);

    List<Ship> listShips = player.setup(height, width, mapOfFleet);
    System.out.println("fleet spec given: " + fleetJsonNode);

    //made a board we can reference (or set)
    data.setShips(listShips);

    FleetJson fleetJson = new FleetJson(shipArray(listShips));

    //SetupJson setupJson = new SetupJson(fleetJson);

    JsonNode jsonResponse = JsonUtils.serializeRecord(fleetJson);

    MessageJson message = new MessageJson("setup", jsonResponse);

    //added
    JsonNode finalMessage = JsonUtils.serializeRecord(message);
    System.out.println(finalMessage);

    this.out.println(finalMessage);
  }


  /**
   * Given a list of ships, converts each one to ship jsons and returns them in an array
   *
   * @param listShips the list ships
   * @return the ship json [ ]
   */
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


  //remade the fleetmap thing in one method
  private Map<ShipType, Integer> makeFleetMap2(JsonNode fleetJsonNode) {
    Map<ShipType, Integer> map = new HashMap<>();

    JsonNode carrierJsonNode = fleetJsonNode.get("CARRIER");
    int carrierJson = mapper.convertValue(carrierJsonNode, Integer.class);
    map.put(ShipType.CARRIER, carrierJson);

    JsonNode battleShipJsonNode = fleetJsonNode.get("BATTLESHIP");
    int battleShipJson = mapper.convertValue(battleShipJsonNode, Integer.class);
    map.put(ShipType.BATTLESHIP, battleShipJson);

    JsonNode destroyerJsonNode = fleetJsonNode.get("DESTROYER");
    int destroyerJson = mapper.convertValue(destroyerJsonNode, Integer.class);
    map.put(ShipType.DESTROYER, destroyerJson);

    JsonNode submarineJsonNode = fleetJsonNode.get("SUBMARINE");
    int submarineJson = mapper.convertValue(submarineJsonNode, Integer.class);
    map.put(ShipType.SUBMARINE, submarineJson);

    return map;
  }


/*
  *//**
   * Given a list of ship amounts, returns a hashmap of their specifications
   *
   * @return a hashmap of fleet sizes
   *//*
  private Map<ShipType, Integer> makeMap(ArrayList<Integer> nums) {
    Map<ShipType, Integer> map = new HashMap<>();
    map.put(ShipType.CARRIER, nums.get(0));
    map.put(ShipType.BATTLESHIP, nums.get(1));
    //switched submarine and destroyer
    map.put(ShipType.DESTROYER, nums.get(2));
    map.put(ShipType.SUBMARINE, nums.get(3));
    return map;
  }

  *//**
   * Given a JsonNode holding a fleet of ships, returns a hashmap of the fleet
   *
   * @return a hashmap of fleet specifications
   *//*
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
  */


  /**
   * Parses the given arguments as a TakeShots message and returns the
   * player's TakeShots response.
   */
  private void handleTakeShots(JsonNode arguments) {
    List<Coord> shots = this.player.takeShots();
    CoordJson[] coords = new CoordJson[shots.size()];
    for (int i = 0; i < shots.size(); i++) {
      coords[i] = new CoordJson(shots.get(i).getX(), shots.get(i).getY());
    }
    //
    CoordinatesJson coordList = new CoordinatesJson(coords);


    //TakeShotsJson takeShotsJson = new TakeShotsJson(coordList);
    //ut cordlist instead of takeShots
    JsonNode jsonResponse = JsonUtils.serializeRecord(coordList);

    MessageJson message = new MessageJson("take-shots", jsonResponse);

    //added
    JsonNode finalMessage = JsonUtils.serializeRecord(message);
    System.out.println(finalMessage);
    this.out.println(finalMessage);
  }

  /**
   * Parses the given arguments as a ReportDamage message and returns the
   * player's ReportDamage response.
   */
  private void handleReportDamage(JsonNode arguments) {
    JsonNode coordinates = arguments.get("coordinates");
    CoordJson[] coordList = mapper.convertValue(coordinates, CoordJson[].class);

    List<CoordJson> newCoordJsList = Arrays.stream(coordList).toList();
    List<Coord> shots = new ArrayList<>();
    /*
    for (CoordJson coordJson : newCoordJsList) { // converts to Coord
      Coord c = new Coord(coordJson.xcoord(), coordJson.ycoord());
      shots.add(c);
    }
    */

    for(int i = 0; i < coordList.length; i++) {
      CoordJson coordJson = coordList[i];
      Coord c = new Coord(coordJson.xcoord(), coordJson.ycoord());
      shots.add(c);
    }

    /*// updates AI game board with the shots
    this.data.getBoard().updateBoard(shots);*/

    // filters successful hits
    List<Coord> damage = this.player.reportDamage(shots);

    // updates AI game board with the shots
    this.data.getBoard().updateBoard(shots);

    CoordJson[] damageJs = new CoordJson[damage.size()];
    //CoordinatesJson damageJs = new CoordinatesJson(new CoordJson[damage.size()]);
    for (int i = 0; i < damage.size(); i++) { // converts to CoordJson
      CoordJson c = new CoordJson(damage.get(i).getX(), damage.get(i).getY());
      damageJs[i] = c;
    }

    //ReportDamageJson reportDamageJson = new ReportDamageJson(new CoordinatesJson(damageJs));
    CoordinatesJson reportDamageJson = new CoordinatesJson(damageJs);

    JsonNode jsonResponse = JsonUtils.serializeRecord(reportDamageJson);
    MessageJson message = new MessageJson("report-damage", jsonResponse);

    //added
    JsonNode finalMessage = JsonUtils.serializeRecord(message);
    this.out.println(finalMessage);
  }

  /**
   * Parses the given arguments as a SuccessfulHits message and returns the
   * player's SuccessfulHits response.
   * TODO do we need to do anything to our board here? or is it just returning empty args to the server?
   * TODO maybe this could be used for our take shots algorithm later...
   */
  private void handleSuccess(JsonNode arguments) {
    SuccessfulHitsJson successfulHitsJson = new SuccessfulHitsJson();
    JsonNode jsonResponse = JsonUtils.serializeRecord(successfulHitsJson);
    MessageJson message = new MessageJson("successful-hits", jsonResponse);
    this.out.println(message);
  }

  /**
   * Parses the given arguments as an Endgame message and returns the
   * player's EndGame response.
   * TODO same question as above. How does the server know all of our ships are down? Is it still only based on the amount of shots we can make?
   */
  private void handleEndGame(JsonNode arguments) {
    //EndGameJson successfulHitsJson = new EndGameJson();
    JsonNode result = arguments.get("result");
    JsonNode reason = arguments.get("reason");

    System.out.println("result: " + result + " reason: " + reason);

    JsonNode jsonResponse = JsonNodeFactory.instance.objectNode();

    //EndGameJson successfulHitsJson = new EndGameJson();

    System.out.println(jsonResponse + "response");

    MessageJson message = new MessageJson("end-game", jsonResponse);
    JsonNode finalMessage = JsonUtils.serializeRecord(message);

    System.out.println(finalMessage);
    this.out.println(finalMessage);
  }
}