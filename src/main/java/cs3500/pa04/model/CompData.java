package cs3500.pa03.model;

import java.util.ArrayList;
import java.util.Random;

/**
 * Representation of a player controlled artificially by the computer.
 */
public class CompData extends PlayerData {
  private final Random rand;

  /**
   * Instantiates a new CompData.
   *
   * @param board the player's board
   * @param shots the shots taken by the player
   */
  public CompData(GameBoard board, ArrayList<Coord> shots) {
    super(board, shots);
    this.rand = new Random();
  }

  /**
   * Instantiates a new CompData.
   *
   * @param board the player's board
   * @param shots the shots taken by the player
   * @param seed  the seed to determine randomness of the shots taken by the player.
   */
  public CompData(GameBoard board, ArrayList<Coord> shots, int seed) {
    super(board, shots);
    this.rand = new Random(seed);
  }

  /**
   * Instantiates a new CompData given a Random.
   *
   * @param board the player's board
   * @param shots the shots taken by the player
   * @param rand  determines the randomness of the shots taken by the player.
   */
  public CompData(GameBoard board, ArrayList<Coord> shots, Random rand) {
    super(board, shots);
    this.rand = rand;
  }

  /**
   * Gets shots taken by the player.
   *
   * @return the shots
   */
  @Override
  public ArrayList<Coord> getShots() {
    ArrayList<Coord> coords = new ArrayList<>();
    for (int i = 0; i < this.getBoard().activeShips(); i++) {
      Coord c = new Coord(rand.nextInt(this.getBoard().getGameBoard()[0].length),
          rand.nextInt(this.getBoard().getGameBoard().length), false);
      coords.add(c);
    }
    return coords;
  }
}