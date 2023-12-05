package utility;

import java.util.Scanner;

/**
 * InputHandler class handles user input operations for the Train Departure project.
 */
public class InputHandler {

  private Scanner scanner;

  /**
   * Constructor for InputHandler class.
   * Initializes the scanner to read user input.
   */
  public InputHandler() {
    scanner = new Scanner(System.in);
  }

  /**
   * Reads a string input from the user with the specified input type.
   *
   * @param inputType The type of input
   * @return The string input provided by the user.
   */
  public String readStringInput(String inputType) {
    String inputString = "";
    boolean flag = false;
    while (!flag) {
      System.out.println("Please input the " + inputType + ":");
      if (!scanner.hasNextInt()) {
        inputString = scanner.nextLine();
        flag = true;
      } else {
        System.out.println("Please enter a valid string!");
        scanner.next();
      }
    }
    return inputString;
  }

  /**
   * Reads an integer input from the user with the specified input type.
   *
   * @param inputType The type of input
   * @return The integer input provided by the user.
   */
  public int readIntegerInput(String inputType) {
    int inputInteger = 0;
    boolean flag = false;
    while (!flag) {
      System.out.println("Please input the " + inputType + ":");
      if (scanner.hasNextInt()) {
        inputInteger = scanner.nextInt();
        flag = true;
      } else {
        System.out.println("Please enter a valid integer!");
        scanner.next();
      }
    }
    return inputInteger;
  }

  /**
   * Closes the scanner object.
   */
  public void closeScanner() {
    scanner.close();
  }
}
