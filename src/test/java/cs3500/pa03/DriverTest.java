package cs3500.pa03;

import static cs3500.pa03.Driver.main;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Array;
import org.junit.jupiter.api.Test;

/**
 * Test the Driver
 */
class DriverTest {

  /**
   * Test the main method.
   */
  @Test
  public void testMain() {
    String[] args = {"1", "2", "3"};
    assertThrows(IllegalArgumentException.class,
        () -> main(args));
  }
}