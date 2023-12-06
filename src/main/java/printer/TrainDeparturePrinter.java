
package printer;

import java.time.LocalTime;
import traindeparture.TrainDeparture;


/**
 * This class represents a Printer for the TrainDeparture Details.
 * It will handle the printing functionality for the TrainSchedule.
 *
 * @author Sofiya Yasim Ibrahim Ali
 * @version 1.0 24. November 2023
 */


public class TrainDeparturePrinter {

  /** This method prints the details of a train departure.
   * It prints the train number, line, destination, track number, departure time and delay.
   *
   * @param departure The train departure to print.
   */
  public void printTrainDepartureDetails(TrainDeparture departure) {
    System.out.println("Train Departure Details:");
    System.out.println("Departure Time: " + departure.getDepartureTime());
    System.out.println("Line: " + departure.getLine());
    System.out.println("Train Number: " + departure.getTrainNumber());
    System.out.println("Destination: " + departure.getDestination());
    System.out.println("Delay: " + departure.getDelay());
    // Check if the track number is greater than 0, print it if yes
    if (departure.getTrackNumber() > 0) {
      System.out.println("Track: " + departure.getTrackNumber());
    } else {
      System.out.println();
    }
    System.out.println();
    }


  /**
   * Prints the option to add a departure without a track number.
   */
  public void printAddWithoutTrack() {
    System.out.println("1. Add without track number");
  }

  /**
   * Prints the option to add a departure with a track number.
   */
  public void printAddWithTrack() {
    System.out.println("2. Add with track number");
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
    System.out.println("6. Assign Track to Departure");
    System.out.println("7. Add Delay to Departure");
    System.out.println("8. Update Clock");
    System.out.println("9. Exit");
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


  /**
   * Prints the message that asks the user to enter a new clock time.
   */
  public void printEnterNewClockTime() {
    System.out.print("Enter the new clock time (HH:mm): ");
  }

  /**
   * Prints the message to indicate that the clock cannot be set earlier than the current time.
   */
  public void printInvalidClockTime() {
    System.out.println("Invalid time! The new clock time cannot be earlier than the current time.");
  }

  /**
   * Prints the message to indicate that the clock has been updated.
   *
   * @param newTime The new clock time.
   */
  public void printClockUpdated(LocalTime newTime) {
    System.out.println("Clock updated successfully. New time is: " + newTime);
  }

  /**
   * Prints the message that asks the user to enter a train number to assign a track.
   */
  public void printEnterTrainNumberToAssignTrack() {
    System.out.print("Enter the train number to assign a track: ");
  }

  public void printEnterTrainNumberToAddDelay() {
    System.out.print("Enter the train number to add delay: ");
  }

}
