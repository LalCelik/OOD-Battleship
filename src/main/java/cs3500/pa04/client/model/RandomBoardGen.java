package cs3500.pa04.client.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Generates random board
 */
public class RandomBoardGen {

  ArrayList<Coord> coordsChecked = new ArrayList<>();

  public static List<Ship> lalSetup(int height, int width, Map<ShipType, Integer> specifications) {

    List<Ship> emptShips = new ArrayList<>();

    GameBoard board = new GameBoard(height, width, emptShips);
    List<Ship> newShip = new ArrayList<>();

    int numOfCarrier = specifications.get(ShipType.CARRIER);
    int numOfBattleShip = specifications.get(ShipType.BATTLESHIP);
    int numOfDestroyer = specifications.get(ShipType.DESTROYER);
    int numOfSubmarine = specifications.get(ShipType.SUBMARINE);

    RandomBoardGen randBoard = new RandomBoardGen();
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

/*
  @Override
  public List<Ship> meredithSetup(int height, int width, Map<ShipType, Integer> specifications) {

    List<Ship> ships = new ArrayList<>();
    for (int j = 0; j < specifications.get(ShipType.BATTLESHIP); j++) {
      ships.add(new Ship(ShipType.BATTLESHIP, new ArrayList<Coord>()));
    }
    for (int j = 0; j < specifications.get(ShipType.CARRIER); j++) {
      ships.add(new Ship(ShipType.CARRIER, new ArrayList<Coord>()));
    }
    for (int j = 0; j < specifications.get(ShipType.SUBMARINE); j++) {
      ships.add(new Ship(ShipType.SUBMARINE, new ArrayList<Coord>()));
    }
    for (int j = 0; j < specifications.get(ShipType.DESTROYER); j++) {
      ships.add(new Ship(ShipType.DESTROYER, new ArrayList<Coord>()));
    }
    ships.sort(Comparator.comparingInt((Ship ship) -> ship.getType().getLength()));
    Collections.shuffle(ships, rand);

    for (int i = 0; i < ships.size(); i++) {
      for (int j = 0; j < ships.get(i).getType().getLength(); j++) {
        ships.get(i).getCoords().add(new Coord(i, j, true));
      }
    }

    return ships;
  }
  */

  public Ship getRandomCoordFirst(GameBoard board, ShipType shipType) {

    ArrayList<Coord> arrayCoordThisShip = new ArrayList<>();
    Ship newShip = new Ship(shipType, arrayCoordThisShip);
    Random rand = new Random();

    int randHeight2 = rand.nextInt(board.getHeight());
    int randWidth2 = rand.nextInt(board.getWidth());

    //switched height and width
    Coord initalCoord = board.getGameBoard()[randHeight2][randWidth2];

    //switched height and width it used to be [width][height]
    while (!isFreeOneCoord(initalCoord, board, shipType)) { //&& !(coordsChecked.contains(initalCoord))) {
      randWidth2 = rand.nextInt(board.getWidth());
      randHeight2 = rand.nextInt(board.getHeight());
      initalCoord = board.getGameBoard()[randHeight2][randWidth2];
    }

    if(canGoUp(initalCoord, board, shipType)) {
      ArrayList<Coord> cord = goUpCoord(initalCoord, board, shipType);
      coordsChecked.addAll(cord);
      newShip = new Ship( shipType, cord);
      //newShip.changeCoordTo(cord);

    } else if(canGoRight(initalCoord, board, shipType)) {
      // List<Coord> cord = goRightCoord(initalCoord, board, shipType);
      ArrayList<Coord> cord = goRightCoord(initalCoord, board, shipType);
      coordsChecked.addAll(cord);
      newShip = new Ship( shipType, cord);
      //newShip.changeCoordTo(cord);

    } else if(canGoLeft(initalCoord, board, shipType)) {
      ArrayList<Coord> cord = goLeftCoord(initalCoord, board, shipType);
      coordsChecked.addAll(cord);
      newShip = new Ship( shipType, cord);

    } else if(canGoDown(initalCoord, board, shipType)) {
      ArrayList<Coord> cord = goDownCoord(initalCoord, board, shipType);
      coordsChecked.addAll(cord);
      newShip = new Ship( shipType, cord);
    }
    //coordsChecked.clear();
    return newShip;
  }

  /**
   * Checks if this coord
   * is valid. It checks
   * if it can be placed
   * either top, left, right
   * or bottom. Also checks
   * if it is in bounds and isn't
   * already a ship.
   *
   * @param board user board
   * @param shipType ship type
   * @param coord this coord
   *
   */
  public boolean isFreeOneCoord(Coord coord, GameBoard board, ShipType shipType) {
    return !coord.getContainsShip()
        && (canGoDown(coord, board, shipType)
        || canGoRight(coord, board, shipType)
        || canGoLeft(coord, board, shipType)
        || canGoUp(coord, board, shipType));
  }

  /**
   * Checks if given coord
   * is valid
   *
   * @param cor given coord
   * @param board this board
   */
  public boolean isValidFirstCoord(Coord cor, GameBoard board) {
    if(cor.getX() < board.getWidth()
        && cor.getX() > 0
        && cor.getY() < board.getHeight()
        && cor.getY() > 0) {
      return true;
    } else {
      return false;
    }
  }

  /**
   * Checks if this ship can be
   * built upwards from the
   * first coord
   *
   * @param board this board
   * @param firstCoord the first cord of
   *                   ship
   * @param shipType the type of ship
   *
   */
  public boolean canGoUp(Coord firstCoord, GameBoard board, ShipType shipType) {
    boolean canGo = true;
    for (int i = 0; i < shipType.getLength(); i++) {
      if (firstCoord.getY() - i >= 0) {
        // x y
        Coord thisCoord = board.getGameBoard()[firstCoord.getY() - i][firstCoord.getX()];
        if (thisCoord.getContainsShip()) {
          canGo = false;
        }
      } else {
        canGo = false;
      }
    }
    return canGo;
  }

  /**
   * Checks if this ship can be
   * built down from the
   * first coord
   *
   * @param board this board
   * @param firstCoord the first cord of
   *                   ship
   * @param shipType the type of ship
   *
   */

  public boolean canGoDown(Coord firstCoord, GameBoard board, ShipType shipType) {
    boolean canGo = true;
    for (int i = 0; i < shipType.getLength(); i++) {
      if(firstCoord.getY() + i < board.getHeight()) {
        Coord thisCoord = board.getGameBoard()[firstCoord.getY() + i][firstCoord.getX()];

        if (thisCoord.getContainsShip()) {
          canGo = false;
        } else {
          canGo = true;
        }
      } else {
        canGo = false;
      }
    }
    return canGo;
  }

  /**
   * Checks if this ship can be
   * built to right from the
   * first coord
   *
   * @param board this board
   * @param firstCoord the first cord of
   *                   ship
   * @param shipType the type of ship
   *
   */
  //y x
  public boolean canGoRight(Coord firstCoord, GameBoard board, ShipType shipType) {
    boolean canGo = true;
    for (int i = 0; i < shipType.getLength(); i++) {
      if(firstCoord.getX() + i < board.getWidth()) {
        Coord thisCoord = board.getGameBoard()[firstCoord.getY()][firstCoord.getX() + i];
        if (thisCoord.getContainsShip()) {
          canGo = false;
        }
      } else {
        canGo = false;
      }
    }
    return canGo;
  }

  /**
   * Checks if this ship can be
   * built to left from the
   * first coord
   *
   * @param board this board
   * @param firstCoord the first cord of
   *                   ship
   * @param shipType the type of ship
   *
   */
  //x y
  public boolean canGoLeft(Coord firstCoord, GameBoard board, ShipType shipType) {
    boolean canGo = true;

    for (int i = 0; i < shipType.getLength(); i++) {
      if(firstCoord.getX() - i >= 0) {
        //board y x
        Coord thisCoord = board.getGameBoard()[firstCoord.getY()][firstCoord.getX() - i];
        if (thisCoord.getContainsShip()) {
          canGo = false;
        }
      } else {
        canGo = false;
      }
    }
    return canGo;
  }

  /**
   * Takes list of coords to the
   * right of the first coord
   * for the ship type size
   *
   * @param board this board
   * @param firstCoord the first cord of
   *                   ship
   * @param shipType the type of ship
   *
   * @return list of coordinates
   *
   */
  //y x
  public ArrayList<Coord> goRightCoord(Coord firstCoord, GameBoard board, ShipType shipType) {

    ArrayList<Coord> listCoord = new ArrayList<>();
    for (int i = 0; i < shipType.getLength(); i++) {

      Coord thisCoord = board.getGameBoard()[firstCoord.getY()][firstCoord.getX() + i];
      thisCoord.setContainsShip();
      listCoord.add(thisCoord);
    }
    return listCoord;
  }

  /**
   * Takes list of coords to the
   * left of the first coord
   * for the ship type size
   *
   * @param board this board
   * @param firstCoord the first cord of
   *                   ship
   * @param shipType the type of ship
   *
   * @return list of coordinates
   *
   */
  public ArrayList<Coord> goLeftCoord(Coord firstCoord, GameBoard board,ShipType shipType) {

    ArrayList<Coord> listCoord = new ArrayList<>();
    for (int i = 0; i < shipType.getLength(); i++) {

      Coord thisCoord = board.getGameBoard()[firstCoord.getY()][firstCoord.getX() - i];
      thisCoord.setContainsShip();
      listCoord.add(thisCoord);
    }
    return listCoord;
  }

  /**
   * Takes list of coords
   * above of the first coord
   * for the ship type size
   *
   * @param board this board
   * @param firstCoord the first cord of
   *                   ship
   * @param shipType the type of ship
   *
   * @return list of coordinates
   *
   */
  public ArrayList<Coord> goUpCoord(Coord firstCoord, GameBoard board,ShipType shipType) {
    ArrayList<Coord> listCoord = new ArrayList<>();
    for (int i = 0; i < shipType.getLength(); i++) {
      Coord thisCoord = board.getGameBoard()[firstCoord.getY() - i][firstCoord.getX()];
      thisCoord.setContainsShip();
      listCoord.add(thisCoord);
    }
    return listCoord;
  }

  /**
   * Takes list of coords
   * down of the first coord
   * for the ship type size
   *
   * @param board this board
   * @param firstCoord the first cord of
   *                   ship
   * @param shipType the type of ship
   *
   * @return list of coordinates
   */
  public ArrayList<Coord> goDownCoord(Coord firstCoord, GameBoard board,ShipType shipType) {

    ArrayList<Coord> listCoord = new ArrayList<>();
    for (int i = 0; i < shipType.getLength(); i++) {

      Coord thisCoord = board.getGameBoard()[firstCoord.getY() + i][firstCoord.getX()];
      thisCoord.setContainsShip();
      listCoord.add(thisCoord);
    }
    return listCoord;
  }
}
