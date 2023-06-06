package cs3500.pa04.client.controller.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Test CompPlayer class.
 */
class CompPlayerTest {
  private AiPlayer compPlayer;
  private Map<ShipType, Integer> map;

  /**
   * Innit.
   */
  @BeforeEach
  public void innit() {
    List<Ship> ships = new ArrayList<>(List.of(new Ship(ShipType.SUBMARINE, new ArrayList<>(
        Arrays.asList(new Coord(0, 0, true),
            new Coord(1, 0, true), new Coord(2, 0, true))))));
    ArrayList<Coord> shots = new ArrayList<>(List.of(new Coord(0, 0, false),
        new Coord(0, 1, false),
        new Coord(0, 2, false)));
    compPlayer = new AiPlayer(new AiData(new GameBoard(8, 8, ships), shots), 8);
    map = new HashMap<>();
    map.put(ShipType.BATTLESHIP, 2);
    map.put(ShipType.CARRIER, 2);
    map.put(ShipType.SUBMARINE, 2);
    map.put(ShipType.DESTROYER, 2);
  }

  /**
   * Test setup method.
   */
  @Test
  public void testSetup() {
    List<Ship> ships = compPlayer.setup(8, 8, map);
    assertEquals(0, ships.get(0).getCoords().get(2).getX());
    assertEquals(1, ships.get(1).getCoords().get(1).getX());
    assertEquals(2, ships.get(2).getCoords().get(0).getX());
  }

  /**
   * Test reportDamage method.
   */
  @Test
  public void testReportDamage() {
    assertEquals(0,
        compPlayer.reportDamage(new ArrayList<>(List.of(new Coord(2, 0, false),
            new Coord(4, 4, false),
            new Coord(2, 6, false)))).size());
  }

}