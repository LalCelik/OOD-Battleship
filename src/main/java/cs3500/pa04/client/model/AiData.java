package cs3500.pa04.client.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Representation of a player controlled artificially by the computer.
 */
public class AiData extends PlayerData {
  private final Random rand;

  private ArrayList<Coord> shotList = new ArrayList<>();

  /**
   * Instantiates a new CompData.
   *
   * @param board the player's board
   * @param shots the shots taken by the player
   */
  public AiData(GameBoard board, ArrayList<Coord> shots) {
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
  public AiData(GameBoard board, ArrayList<Coord> shots, int seed) {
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
  public AiData(GameBoard board, ArrayList<Coord> shots, Random rand) {
    super(board, shots);
    this.rand = rand;
  }

  /**
   * Gets shots taken by the player.
   *
   * @return the shots
   */
/*
  @Override
  public ArrayList<Coord> getShots2() {
    ArrayList<Coord> coords = new ArrayList<>();

    System.out.println("im in get shots");
    boolean isValid = false;

    for (int i = 0; i < this.getBoard().activeShips(); i++) {
      System.out.println("im in first loop");
      int x = rand.nextInt(this.getBoard().getGameBoard()[0].length);
      int y = rand.nextInt(this.getBoard().getGameBoard().length);
      Coord temp = new Coord(x, y);
      while (!isValid || !shotList.contains(temp)) { //stuck here
        System.out.println("im in while loop");
        x = rand.nextInt(this.getBoard().getGameBoard()[0].length);
        y = rand.nextInt(this.getBoard().getGameBoard().length);
        temp = new Coord(x, y);
      }
          System.out.println("im in if state :)");
          isValid = true;
          coords.add(temp);
          shotList.add(temp);
        //isValid = shotList.contains(temp);
     // coords.add(temp);
     // shotList.add(temp);
    }
    return coords;
  }
  */

  public ArrayList<Coord> getShots() {
    ArrayList<Coord> coords = new ArrayList<>();

    int width = this.getBoard().getGameBoard()[0].length;
    int length = this.getBoard().getGameBoard().length;
    int activeShips = this.getBoard().activeShips();
    int numShotsLeft = Math.min((width * length) - shotList.size(), activeShips);

    //added - 1
    for (int i = 0; i < numShotsLeft; i++) {
      int x = rand.nextInt(width);
      int y = rand.nextInt(length);
      Coord initCoord = new Coord(x, y);

      while (shotList.contains(initCoord)) {
        x = rand.nextInt(this.getBoard().getGameBoard()[0].length);
        y = rand.nextInt(this.getBoard().getGameBoard().length);
        initCoord = new Coord(x, y);
      }

      shotList.add(initCoord);
      coords.add(initCoord);
    }
    return coords;
  }




/*
  @Override
  public ArrayList<Coord> getShots(ArrayList<Coord> alreadyHit, GameBoard board) {
    ArrayList<Coord> coords = new ArrayList<>();

    int randHeight2 = rand.nextInt(board.getWidth());
    int randWidth2 = rand.nextInt(board.getHeight());
    Coord initalCoord = board.getGameBoard()[randWidth2][randHeight2];

    while (!alreadyHit.contains(initalCoord)) { //&& !(coordsChecked.contains(initalCoord))) {
      randHeight2 = rand.nextInt(board.getWidth());
      randWidth2 = rand.nextInt(board.getHeight());
      initalCoord = board.getGameBoard()[randWidth2][randHeight2];
    }

    for (int i = 0; i < this.getBoard().activeShips(); i++) {
      Coord c = new Coord(rand.nextInt(this.getBoard().getGameBoard()[0].length),
          rand.nextInt(this.getBoard().getGameBoard().length));
      coords.add(c);
    }
    return coords;
  }
  */

/*

  @Override
  public ArrayList<Coord> getShots(ArrayList<Coord> alreadyHit) {
    ArrayList<Coord> coords = new ArrayList<>();


    for (int i = 0; i < this.getBoard().activeShips(); i++) {
      Coord c = new Coord(rand.nextInt(this.getBoard().getGameBoard()[0].length),
          rand.nextInt(this.getBoard().getGameBoard().length));
      coords.add(c);
    }
    return coords;
  }
*/


}