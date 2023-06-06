package cs3500.pa04.client.model;

/**
 * Representation of a coordinate on a board in a game of BattleSalvo.
 */
public class Coord {
  private final int xcoord;
  private final int ycoord;
  private boolean isVisited;
  private boolean containsShip;

  /**
   * Instantiates a new Coord.
   *
   * @param x            the x
   * @param y            the y
   * @param containsShip whether it contains a ship
   */
  public Coord(int x, int y, boolean containsShip) {
    this.xcoord = x;
    this.ycoord = y;
    this.isVisited = false;
    this.containsShip = containsShip;
  }

  /**
   * Changes this coordinate to be visited by the opposing player.
   */
  void hit() {
    this.isVisited = true;
  }

  /**
   * Gets whether this coordinate has been visited.
   *
   * @return the visited
   */
  public boolean getVisited() {
    return isVisited;
  }

  /**
   * Gets the x of this coordinate.
   *
   * @return the x
   */
  public int getX() {
    return this.xcoord;
  }

  /**
   * Gets the y of this coordinate.
   *
   * @return the y
   */
  public int getY() {
    return this.ycoord;
  }

  /**
   * Gets whether this coordinate contains a ship.
   *
   * @return the contains ship
   */
  public boolean getContainsShip() {
    return containsShip;
  }

  /**
   * Changes this coordinate to contain a ship.
   */
  public void changeContainsShip() {
    this.containsShip = true;
  }
}
