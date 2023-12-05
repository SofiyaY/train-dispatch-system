package utility;

import java.time.LocalTime;
import java.util.Scanner;

/**
 * The InputHandler class manages user input operations for the Train Departure project.
 * It handles reading user input using a Scanner object.
 */
public class InputHandler {
  private Scanner intScanner;
  private Scanner stringScanner;

  private Scanner localTimeScanner;

  /**
   * Constructor for InputHandler class that initializes scanners for integers and strings.
   */
  public InputHandler() {
    intScanner = new Scanner(System.in);
    stringScanner = new Scanner(System.in);
  }

  /**
   * Reads an integer input from the user.
   *
   * @return The integer input provided by the user.
   */
  public int readIntegerInput() {
    while (true) {
      if (intScanner.hasNextInt()) {
        return intScanner.nextInt();
      } else {
        System.out.println("Invalid input! Please enter an integer.");
        intScanner.next(); // Consume invalid input
      }
    }
  }

  /**
   * Reads a string input from the user.
   *
   * @return The string input provided by the user.
   */
  public String readStringInput() {
    while (true) {
      if (stringScanner.hasNextLine()) {
        return stringScanner.nextLine();
      } else {
        System.out.println("Invalid input! Please enter a valid string.");
        stringScanner.next(); // Consume invalid input
      }
    }
  }

  /**
   * Reads a time input from the user.
   * @return The time input provided by the user.
   */

  public String readLocalTimeInput() {
    while (true) {
      String input = stringScanner.nextLine();
      String[] parts = input.split(":");

      if (parts.length == 2 && parts[0].matches("\\d+") && parts[1].matches("\\d+")) {
        int hours = Integer.parseInt(parts[0]);
        int minutes = Integer.parseInt(parts[1]);

        if (hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59) {
          return String.format("%02d:%02d", hours, minutes);
        }
      }

      System.out.println("Invalid input! Please enter time in HH:mm format.");
    }
  }

  /**
   * Closes the scanners.
   */
  public void closeScanners() {
    intScanner.close();
    stringScanner.close();

  }
}
