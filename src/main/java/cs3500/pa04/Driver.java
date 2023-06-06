package cs3500.pa04;

import cs3500.pa04.client.controller.ConsoleController;
import java.io.InputStreamReader;

/**
 * This is the main driver of this project.
 */
public class Driver {
  /**
   * Project entry point
   *
   * @param args - no command line args required
   */
  public static void main(String[] args) {
    if (args.length == 0) {
      ConsoleController c = new ConsoleController(new InputStreamReader(System.in), System.out);
      c.play();
    } else {
      throw new IllegalArgumentException();
    }
  }
}