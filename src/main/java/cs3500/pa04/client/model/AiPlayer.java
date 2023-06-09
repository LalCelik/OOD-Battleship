package cs3500.pa04.client.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Representation of a player in BattleSalvo controlled artificially by the computer.
 */
public class AiPlayer implements Player {

  private final Random rand;
  private final AiData data;
  private RandomBoardGen randBoard;

  /**
   * Instantiates a new CompPlayer.
   *
   * @param data the data of the player.
   * @param seed the seed of randomness for the placement of ships on the player's game board.
   */
  public AiPlayer(AiData data, int seed) {
    this.data = data;
    this.rand = new Random(seed);
  }

  /**
   * Instantiates a new CompPlayer.
   *
   * @param data the data
   */
  public AiPlayer(AiData data) {
    this.data = data;
    this.rand = new Random();
  }

  /**
   * Instantiates a new CompData given a Random.
   *
   * @param data the data
   * @param rand the randomness of the placement of the ships on the player's game board
   */
  public AiPlayer(AiData data, Random rand) {
    this.data = data;
    this.rand = rand;
  }

  /**
   * Get the player's name.
   *
   * @return the player's name
   */
  @Override
  public String name() {
    return null;
  }

  /**
   * Given the specifications for a BattleSalvo board, return a list of ships with their locations
   * on the board.
   *
   * @param height the height of the board, range: [6, 15] inclusive
   * @param width the width of the board, range: [6, 15] inclusive
   * @param specifications a map of ship type to the number of occurrences each ship should
   *                       appear on the board
   * @return the placements of each ship on the board
   */
  @Override
  public List<Ship> setup(int height, int width, Map<ShipType, Integer> specifications) {

      List<Ship> emptShips = new ArrayList<>();

      GameBoard board = new GameBoard(height, width, emptShips);
      List<Ship> newShip = new ArrayList<>();

      int numOfCarrier = specifications.get(ShipType.CARRIER);
      int numOfBattleShip = specifications.get(ShipType.BATTLESHIP);
      int numOfDestroyer = specifications.get(ShipType.DESTROYER);
      int numOfSubmarine = specifications.get(ShipType.SUBMARINE);

      RandomBoardGen randBoard = new RandomBoardGen(rand);
      List<Coord> listCoordAll = new ArrayList<>();
      Coord falseCoord = new Coord(-1, -1);
      listCoordAll.add(falseCoord);

      for(int i = 0; i < numOfCarrier; i++) {
        Ship thisShip = randBoard.getRandomCoordFirst(board, ShipType.CARRIER);
        newShip.add(thisShip);

      }

      for(int i = 0; i < numOfBattleShip; i++) {
        Ship thisShip = randBoard.getRandomCoordFirst(board, ShipType.BATTLESHIP);
        newShip.add(thisShip);
      }

      for(int i = 0; i < numOfDestroyer; i++) {
        Ship thisShip = randBoard.getRandomCoordFirst(board, ShipType.DESTROYER);
        newShip.add(thisShip);
      }

      for(int i = 0; i < numOfSubmarine; i++) {
        Ship thisShip = randBoard.getRandomCoordFirst(board, ShipType.SUBMARINE);
        newShip.add(thisShip);
      }
      //listShips = newShip;
      return newShip;
    }

  /**
   * Returns this player's shots on the opponent's board. The number of shots returned should
   * equal the number of ships on this player's board that have not sunk.
   *
   * @return the locations of shots on the opponent's board
   */

/*

  @Override
  public List<Coord> takeShots() {
    ArrayList<Coord> alreadyHit = new ArrayList<>();
    return data.getShots(alreadyHit, this.data.getBoard());
  }
*/

  @Override
  public List<Coord> takeShots() {

    return this.data.getShots();
  }

/*

  public List<Coord> randShots(GameBoard board, int numberOfShips) {

    List<Coord> coordsShot = new ArrayList<>();
    Random rand = new Random();

    for (int i = 0; i <= numberOfShips; i++) {
      int randWidth = rand.nextInt(board.getHeight());
      int randHeight = rand.nextInt(board.getWidth());
      Coord oneCoord = board.getGameBoard()[randWidth][randHeight];
      coordsShot.add(oneCoord);
    }

    return coordsShot;
  }
*/


  /*
   * Given the list of shots the opponent has fired on this player's board, report which
   * shots hit a ship on this player's board.
   *
   * @param opponentShotsOnBoard the opponent's shots on this player's board
   * @return a filtered list of the given shots that contain all locations of shots that hit a ship
   */


  @Override
  public List<Coord> reportDamage(List<Coord> opponentShotsOnBoard) {
    System.out.println("Im in report damage");

    //this.data.getBoard().updateBoard(opponentShotsOnBoard);

    List<Coord> hits = new ArrayList<>();

    for(Coord c : opponentShotsOnBoard) {
      if(this.data.getBoard().shipCoords().contains(c)) {
        hits.add(c);
        System.out.println("Im in hereeee");
      }
    }

    return hits;
  }







  /*

  @Override
  public List<Coord> reportDamage(List<Coord> opponentShotsOnBoard) {
    System.out.println("Im in report damage");

    this.data.getBoard().updateBoard(opponentShotsOnBoard);

    List<Coord> hits = new ArrayList<>();
    for (Coord coord : opponentShotsOnBoard) {
      int y = coord.getY();
      int x = coord.getX();
      for (int i = 0; i < data.getBoard().getGameBoard().length; i++) {
        for (int j = 0; j < data.getBoard().getGameBoard()[i].length; j++) {
          if (y == data.getBoard().getGameBoard()[i][j].getY()
              && x == data.getBoard().getGameBoard()[i][j].getX()
              && coord.getContainsShip()) {
            hits.add(data.getBoard().getGameBoard()[i][j]);
            System.out.println("\n" + "the x: " + x + " the y: " + y + " HIT");
          }
        }
      }
    }

    return hits;
  }
*/


/*

  @Override
  public List<Coord> reportDamage(List<Coord> opponentShotsOnBoard) {
    System.out.print("im in report damage lal");
    List<Coord> hits = new ArrayList<>();
    for(Coord c: opponentShotsOnBoard) {
      if(c.getContainsShip()) {
        hits.add(c);
      }
    }
    return hits;
  }

*/


  /**
   * Reports to this player what shots in their previous volley returned from takeShots()
   * successfully hit an opponent's ship.
   *
   * @param shotsThatHitOpponentShips the list of shots that successfully hit the opponent's ships
   */
  @Override
  public void successfulHits(List<Coord> shotsThatHitOpponentShips) {
    //NA
  }

  /**
   * Notifies the player that the game is over.
   * Win, lose, and draw should all be supported
   *
   * @param result if the player has won, lost, or forced a draw
   * @param reason the reason for the game ending
   *
   */
  @Override
  public void endGame(GameResult result, String reason) {
    //NA
  }
}