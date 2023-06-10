package cs3500.pa04;

import cs3500.pa04.client.controller.ConsoleController;
import cs3500.pa04.client.controller.ProxyController;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * This is the main driver of BattleSalvo.
 * Enter no command line arguments to play the game in the console.
 * Enter two command line arguments (host, port) to play the game on a server.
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
    } else if (args.length == 2) {
        Driver.runClient(args[0], Integer.parseInt(args[1]));
    }
  }

  /**
   * Plays the BattleSalvo game on the given server
   */
  private static void runClient(String host, int port) {
    Socket server;
    try {
      server = new Socket(host, port);
    } catch (IOException e) {
      throw new RuntimeException("Cannot connect to server");
    }
    ProxyController proxyController = new ProxyController(server);
    proxyController.play();
  }
}