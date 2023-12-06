
package printer;

import java.time.LocalTime;
import traindeparture.TrainDeparture;


/**
 * This class represents a Printer for the TrainDeparture Details.
 * It will handle the printing functionality for the TrainSchedule.
 */
public class TrainDeparturePrinter {

  /** This method prints the details of a train departure.
   * It prints the train number, line, destination, track number, departure time and delay.
   *
   * @param departure The train departure to print.
   */
  public void printTrainDepartureDetails(TrainDeparture departure) {
    System.out.println("Train Departure found:");
    System.out.println("Train Number: " + departure.getTrainNumber());
    System.out.println("Line: " + departure.getLine());
    System.out.println("Destination: " + departure.getDestination());
    System.out.println("Track: " + departure.getTrackNumber());
    System.out.println("Departure Time: " + departure.getDepartureTime());
    System.out.println("Delay: " + departure.getDelay());
    System.out.println();
  }

  /**
   * Prints the welcome message for the train departure menu.
   */
  public void printWelcomeMessage() {
    System.out.println("-------------------------------");
    System.out.println("Welcome to Train Departure Menu");
    System.out.println("-------------------------------");
  }

  /**
   * Prints the exit message for the train departure menu.
   */
  public void printExitMessage() {
    System.out.println("Exiting Train Departure Menu - Have a nice day :)");
  }

  /**
   * Prints the menu for the train departure display menu.
   */
  public void printMenu() {
    System.out.println("Train Schedule Menu:");
    System.out.println("1. Add Train Departure");
    System.out.println("2. Search by Train Number");
    System.out.println("3. Search by Destination");
    System.out.println("4. Remove Departures Before Time");
    System.out.println("5. Display All Departures");
    System.out.println("6. Exit");
    System.out.print("Enter your choice: ");
  }

  /**
   * Prints the message for invalid choice on the menu.
   */
  public void printInvalidChoiceMessage() {
    System.out.println("Invalid choice. Please enter a valid option.");
  }

  /**
   * Prints the message asking the user to enter a train number when adding a train departure.
   */
  public void printEnterTrainNumber() {
    System.out.println("Enter train number:");
  }

  /**
   * Prints the message asking the user to enter a line when adding a train departure.
   */
  public void printEnterLine() {
    System.out.println("Enter line:");
  }

  /**
   * Prints the message asking the user to enter a destination when adding a train departure.
   */
  public void printEnterDestination() {
    System.out.println("Enter destination:");
  }

  /**
   * Prints the message asking the user to enter a track number when adding a train departure.
   */

  public void printEnterTrackNumber() {
    System.out.println("Enter track number:");
  }

  /**
   * Prints the message asking the user to enter a departure time when adding a train departure.
   */
  public void printEnterDepartureTime() {
    System.out.println("Enter departure time (HH:mm):");
  }

  /**
   * Prints the message asking the user to enter a delay time when adding a train departure.
   */
  public void printEnterDelayTime() {
    System.out.println("Enter delay time (HH:mm):");
  }

  /**
   * Prints the message asking the user to enter a train number to search for.
   */
  public void printEnterTrainNumberToSearch() {
    System.out.println("Enter train number to search:");
  }

  /**
   * Prints a message indicating that the train departure was not found.
   */
  public void printTrainDepartureNotFound() {
    System.out.println("Train departure not found.");
  }

  /**
   * Prints the message asking the user to enter a destination to search for.
   */
  public void printEnterDestinationToSearch() {
    System.out.println("Enter destination to search:");
  }

  /**
   * Prints the message indicating that no matching departures were found.
   */
  public void printNoMatchingDepartures() {
    System.out.println("No matching train departures found.");
  }

  /**
   * Prints the message asking the user to enter a time to remove departures before.
   */
  public void printEnterTimeToRemoveDepartures() {
    System.out.println("Enter time to remove departures before (HH:mm):");
  }

  /**
   * Prints the message indicating that departures before a specific time were removed.
   * @param time The time threshold to remove departures before.
   */
  public void printDeparturesRemoved(LocalTime time) {
    System.out.println("Departures before " + time + " removed.");
  }

  /**
   * Prints the message indicating that no train departures are available if the list is empty.
   */
  public void printNoDeparturesAvailable() {
    System.out.println("No train departures available.");
  }

  /**
   * Prints a message indicating that the input is invalid and asking the user to enter a number.
   */
  public void printInvalidInput() {
    System.out.println("Invalid input. Please enter a number.");
  }

  /**
   * Prints a message indicating that the train departure with the same train number already exists.
   */
  public void printSameTrainNumberExists() {
    System.out.println("Train Departure with the same train number already exists.");
  }

}
