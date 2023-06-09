package cs3500.pa04;

import cs3500.pa04.client.controller.ConsoleController;
import cs3500.pa04.client.controller.ProxyController;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

/**
 * This is the main driver of this project.
 */
public class Driver {
  /**
   * Project entry point
   *
   * @param args - no command line args required
   */

  //horizontal --> right (positive x) wlek;l
  //vertical --> down (positive y) asjdlkasd
  public static void main(String[] args) {


    String host = "0.0.0.0";
    int port = 35001;
    try {
      Driver.runClient(host, port);
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
  }

/*
    if (args.length == 0) {
      ConsoleController c = new ConsoleController(new InputStreamReader(System.in), System.out);
      c.play();
    } else {
      throw new IllegalArgumentException();
    }
  }
  */

  private static void runClient(String host, int port)
      throws IOException, IllegalStateException {
    Socket server = new Socket(host, port);
    ProxyController proxyController = new ProxyController(server); //new ConsoleController(new InputStreamReader(System.in), System.out)
    proxyController.play();
  }
}