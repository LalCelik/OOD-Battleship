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
  Random rand;

  RandomBoardGen(Random rand) {
    this.rand = rand;
  }

  public Ship getRandomCoordFirst(GameBoard board, ShipType shipType) {

    ArrayList<Coord> arrayCoordThisShip = new ArrayList<>();
    Ship newShip = new Ship(shipType, arrayCoordThisShip);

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

     if(canGoRight(initalCoord, board, shipType)) {
      // List<Coord> cord = goRightCoord(initalCoord, board, shipType);
      ArrayList<Coord> cord = goRightCoord(initalCoord, board, shipType);
      coordsChecked.addAll(cord);
      newShip = new Ship( shipType, cord);
      //newShip.changeCoordTo(cord);

     } else if(canGoDown(initalCoord, board, shipType)) {
      ArrayList<Coord> cord = goDownCoord(initalCoord, board, shipType);
      coordsChecked.addAll(cord);
      newShip = new Ship( shipType, cord);
    }
/*

    else if(canGoLeft(initalCoord, board, shipType)) {
      ArrayList<Coord> cord = goLeftCoord(initalCoord, board, shipType);
      coordsChecked.addAll(cord);
      newShip = new Ship( shipType, cord);

    }

    if(canGoUp(initalCoord, board, shipType)) {
      ArrayList<Coord> cord = goUpCoord(initalCoord, board, shipType);
      coordsChecked.addAll(cord);
      newShip = new Ship( shipType, cord);
      //newShip.changeCoordTo(cord);

    } else

*/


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

  /*
  public boolean isFreeOneCoord(Coord coord, GameBoard board, ShipType shipType) {
    return !coord.getContainsShip()
        && (canGoDown(coord, board, shipType)
        || canGoRight(coord, board, shipType)
        || canGoLeft(coord, board, shipType)
        || canGoUp(coord, board, shipType));
  }
  */

  public boolean isFreeOneCoord(Coord coord, GameBoard board, ShipType shipType) {
    return !coord.getContainsShip()
        && (canGoDown(coord, board, shipType)
        || canGoRight(coord, board, shipType));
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
    for (int i = 0; i < shipType.getLength() && canGo; i++) {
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
    for (int i = 0; i < shipType.getLength() && canGo; i++) {
      //maybe add - 1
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
