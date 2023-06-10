package cs3500.pa04.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import cs3500.pa04.client.controller.ProxyController;
import cs3500.pa04.client.model.AiData;
import cs3500.pa04.client.model.AiPlayer;
import cs3500.pa04.client.model.Coord;
import cs3500.pa04.client.model.GameBoard;
import cs3500.pa04.client.model.GameResult;
import cs3500.pa04.client.model.GameType;
import cs3500.pa04.client.model.Ship;
import cs3500.pa04.client.model.ShipType;
import cs3500.pa04.json.Message.EndGameJson;
import cs3500.pa04.json.Message.JoinJson;
import cs3500.pa04.json.Message.JsonUtils;
import cs3500.pa04.json.Message.MessageJson;
import cs3500.pa04.json.Message.ReportDamageJsonReq;
import cs3500.pa04.json.Message.SetupJsonRequest;
import cs3500.pa04.json.Message.SuccessfulHitsJson;
import cs3500.pa04.json.Message.TakeShotsJsonReq;
import cs3500.pa04.json.Objects.CoordJson;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProxyControllerTest {
  private ByteArrayOutputStream testLog;
  private ProxyController controller;
  private Mocket socket;

  @BeforeEach
  public void setup() {
    this.testLog = new ByteArrayOutputStream(10000);
    assertEquals("", logToString());
  }

  @Test
  public void testJoin() {
    JoinJson joinJson = new JoinJson("LalCelik", GameType.SINGLE);
    JsonNode jsonSeril = JsonUtils.serializeRecord(joinJson);
    MessageJson message1 = new MessageJson("join", jsonSeril);

    EndGameJson endGameJson = new EndGameJson(GameResult.LOSE, "You lost!");
    JsonNode endGameSeril = JsonUtils.serializeRecord(endGameJson);
    MessageJson message2 = new MessageJson("end-game", endGameSeril);

    ArrayList<MessageJson> recordArray = new ArrayList<>();
    recordArray.add(message1);
    recordArray.add(message2);

    socket = new Mocket(this.testLog, recordArray);

    this.controller = new ProxyController(socket);

    this.controller.play();

    assertTrue(recordArray.size() > 0);
    assertEquals(recordArray.get(0).toString(),
        "{\"method-name\":\"join\",\"arguments\":{\"name\":\"LalCelik\",\"game-type\":\"SINGLE\"}}");
  }

  @Test
  public void testSetup() {

    Map<ShipType, Integer> map = new HashMap<>();
    map.put(ShipType.BATTLESHIP, 1);
    map.put(ShipType.DESTROYER, 1);
    map.put(ShipType.SUBMARINE, 1);
    map.put(ShipType.CARRIER, 1);

    SetupJsonRequest setupJsonReq = new SetupJsonRequest(7,7, map);
    JsonNode jsonSeril = JsonUtils.serializeRecord(setupJsonReq);

    MessageJson message1 = new MessageJson("setup", jsonSeril);

    EndGameJson endGameJson = new EndGameJson(GameResult.LOSE, "You lost!");
    JsonNode endGameSeril = JsonUtils.serializeRecord(endGameJson);
    MessageJson message2 = new MessageJson("end-game", endGameSeril);

    ArrayList<MessageJson> recordArray = new ArrayList<>();
    recordArray.add(message1);
    recordArray.add(message2);

    socket = new Mocket(this.testLog, recordArray);

    this.controller = new ProxyController(socket);

    this.controller.play();

    assertTrue(recordArray.size() > 0);
    assertTrue(recordArray.get(0).toString().contains("BATTLESHIP\":1"));
    assertTrue(recordArray.get(0).toString().contains("CARRIER\":1"));
    assertTrue(recordArray.get(0).toString().contains("DESTROYER\":1"));
    assertTrue(recordArray.get(0).toString().contains("SUBMARINE\":1"));
  }

  @Test
  public void testReportDamage() {
    List<Ship> shipsList = new ArrayList<>();
    ArrayList<Coord> listCoords = new ArrayList<>();
    listCoords.add(new Coord(0,0));
    listCoords.add(new Coord(0,1));
    listCoords.add(new Coord(0,2));
    shipsList.add(new Ship(ShipType.SUBMARINE, listCoords));

    ArrayList<Coord> shotsOnBoard = new ArrayList<>();
    shotsOnBoard.add(new Coord(0,0));
    shotsOnBoard.add(new Coord(2,2));

    GameBoard board = new GameBoard(6, 6, shipsList);
    AiData aiData = new AiData(board, shotsOnBoard);
    AiPlayer aiPlayer = new AiPlayer(aiData);

    CoordJson[] coordJsons = new CoordJson[4];
    coordJsons[0] = new CoordJson(0,0);
    coordJsons[1] = new CoordJson(0,1);
    coordJsons[2] = new CoordJson(0,2);
    coordJsons[3] = new CoordJson(0,3);

    ReportDamageJsonReq coordinatesJson = new ReportDamageJsonReq(coordJsons);

    JsonNode jsonSeril = JsonUtils.serializeRecord(coordinatesJson);
    MessageJson message1 = new MessageJson("report-damage", jsonSeril);
    EndGameJson endGameJson = new EndGameJson(GameResult.LOSE, "You lost!");
    JsonNode endGameSeril = JsonUtils.serializeRecord(endGameJson);
    MessageJson message2 = new MessageJson("end-game", endGameSeril);
    ArrayList<MessageJson> recordArray = new ArrayList<>();
    recordArray.add(message1);
    recordArray.add(message2);

    socket = new Mocket(this.testLog, recordArray);


    this.controller = new ProxyController(socket, aiPlayer, aiData);

    this.controller.play();

    String str = "{\"method-name\":\"report-damage\",\"arguments\":{\"coordinates\"" +
        ":[{\"x\":0,\"y\":0},{\"x\":0,\"y\":1},{\"x\":0,\"y\":2},{\"x\":0,\"y\":3}]}}";

    assertEquals(str, recordArray.get(0).toString());
  }

  @Test
  public void testTakeShots() {

    List<Ship> shipsList = new ArrayList<>();
    ArrayList<Coord> listCoords = new ArrayList<>();
    listCoords.add(new Coord(0,0));
    listCoords.add(new Coord(0,1));
    listCoords.add(new Coord(0,2));
    shipsList.add(new Ship(ShipType.SUBMARINE, listCoords));

    ArrayList<Coord> shotsOnBoard = new ArrayList<>();
    shotsOnBoard.add(new Coord(0,0));
    shotsOnBoard.add(new Coord(2,2));

    GameBoard board = new GameBoard(6, 6, shipsList);
    AiData aiData = new AiData(board, shotsOnBoard);
    AiPlayer aiPlayer = new AiPlayer(aiData);


    CoordJson[] coordJsons = new CoordJson[4];
    coordJsons[0] = new CoordJson(0,0);
    coordJsons[1] = new CoordJson(0,1);
    coordJsons[2] = new CoordJson(0,2);
    coordJsons[3] = new CoordJson(0,3);

    TakeShotsJsonReq joinJson = new TakeShotsJsonReq(coordJsons);
    JsonNode jsonSeril = JsonUtils.serializeRecord(joinJson);
    MessageJson message1 = new MessageJson("take-shots", jsonSeril);

    EndGameJson endGameJson = new EndGameJson(GameResult.LOSE, "You lost!");
    JsonNode endGameSeril = JsonUtils.serializeRecord(endGameJson);
    MessageJson message2 = new MessageJson("end-game", endGameSeril);

    ArrayList<MessageJson> recordArray = new ArrayList<>();
    recordArray.add(message1);
    recordArray.add(message2);

    socket = new Mocket(this.testLog, recordArray);

    this.controller = new ProxyController(socket, aiPlayer, aiData);

    this.controller.play();

    String str = "{\"method-name\":\"take-shots\",\"arguments\":" +
        "{\"coordinates\":[{\"x\":0,\"y\":0},{\"x\":0,\"y\":1},{\"x\":0,\"y\":2},{\"x\":0,\"y\":3}]}}";

    assertTrue(recordArray.size() > 0);
    assertEquals(recordArray.get(0).toString(), str);
  }

  @Test
  public void testSuccessfulHits() {

    SuccessfulHitsJson coordinatesJson = new SuccessfulHitsJson();

    JsonNode jsonSeril = JsonUtils.serializeRecord(coordinatesJson);
    MessageJson message1 = new MessageJson("successful-hits", jsonSeril);

    EndGameJson endGameJson = new EndGameJson(GameResult.LOSE, "You lost!");
    JsonNode endGameSeril = JsonUtils.serializeRecord(endGameJson);
    MessageJson message2 = new MessageJson("end-game", endGameSeril);

    ArrayList<MessageJson> recordArray = new ArrayList<>();
    recordArray.add(message1);
    recordArray.add(message2);

    socket = new Mocket(this.testLog, recordArray);
    this.controller = new ProxyController(socket);

    this.controller.play();

    String str = "{\"method-name\":\"successful-hits\",\"arguments\":{}}";
    assertEquals(str, recordArray.get(0).toString());
  }

  @Test
  public void testEndGame() {
    EndGameJson endGameJson = new EndGameJson(GameResult.LOSE, "You lost!");
    JsonNode endGameSeril = JsonUtils.serializeRecord(endGameJson);
    MessageJson message = new MessageJson("end-game", endGameSeril);

    ArrayList<MessageJson> recordArray = new ArrayList<>();
    recordArray.add(message);

    socket = new Mocket(this.testLog, recordArray);
    this.controller = new ProxyController(socket);

    this.controller.play();

    assertEquals("{\"method-name\":\"end-game\",\"arguments\":{\"result\":\"LOSE\",\"reason\":\"You lost!\"}}", recordArray.get(0).toString());
  }

  private String logToString() {
    return testLog.toString(StandardCharsets.UTF_8);
  }
}
