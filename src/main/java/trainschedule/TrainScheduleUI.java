package trainschedule;

import traindeparture.TrainDepartureUI;
import traindeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.Scanner;
import java.util.List;

  /**
   * TrainScheduleUI class manages the user interface for the train schedule.
   * This class interacts with TrainSchedule by displaying a menu and reading user input.
   * This class manages the program flow for the train schedule.*
   * @author Sofiya Yasim Ibrahim Ali
   * @version 1.0 24. November 2023
   */
  public class TrainScheduleUI {
    private TrainDepartureUI initializer;
    private TrainSchedule trainSchedule;
    private Scanner scanner;

    /**
     * Constructor for TrainScheduleUI.
     * Initializes the train schedule and scanner.
     * Initializes the initializer for the already existing train departures.
     */
    public TrainScheduleUI() {
      trainSchedule = new TrainSchedule();
      scanner = new Scanner(System.in);
      initializer = new TrainDepartureUI();
    }

    /**
     * Starts the train schedule app and displays the menu.
     */
    public void start() {
      welcome();
      int choice = 0;

      while (choice != 6) {
        displayMenu();
        choice = getChoiceFromUser();

        switch (choice) {
          case 1:
            addTrainDepartureFromInput();
            break;
          case 2:
            searchByTrainNumberFromInput();
            break;
          case 3:
            searchByDestinationFromInput();
            break;
          case 4:
            removeDeparturesBeforeTimeFromInput();
            break;
          case 5:
            displayAllTrainDepartures();
            break;
          case 6:
            exit();
            break;
          default:
            System.out.println("Invalid choice. Please enter a valid option.");
            break;
        }
      }
    }

    /**
     * Displays the menu for the train schedule.
     */
    public void displayMenu() {
      System.out.println("\nTrain Schedule Menu:");
      System.out.println("1. Add Train Departure");
      System.out.println("2. Search by Train Number");
      System.out.println("3. Search by Destination");
      System.out.println("4. Remove Departures Before Time");
      System.out.println("5. Display All Departures");
      System.out.println("6. Exit");
      System.out.print("Enter your choice: ");
    }

    /**
     * Adds a new train departure based on user input.
     */
      private void addTrainDepartureFromInput() {
        System.out.println("Enter train number:");
        int trainNumber = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter line:");
        String line = scanner.nextLine();

        System.out.println("Enter destination:");
        String destination = scanner.nextLine();

        System.out.println("Enter track number:");
        String trackNumber = scanner.nextLine();

        System.out.println("Enter departure time (HH:mm):");
        LocalTime departureTime = LocalTime.parse(scanner.nextLine());

        System.out.println("Enter delay time (HH:mm):");
        LocalTime delay = LocalTime.parse(scanner.nextLine());

        TrainDeparture newDeparture = new TrainDeparture(trainNumber, line, destination, trackNumber, departureTime, delay);

        // Legge til ekstra forsinkelse
        System.out.println("Enter additional delay time (HH:mm):");
        LocalTime additionalDelay = LocalTime.parse(scanner.nextLine());
        newDeparture.addDelay(additionalDelay);

        // Tildele spor til togavgang
        System.out.println("Enter track number to assign:");
        String assignedTrack = scanner.nextLine();
        newDeparture.assignTrack(assignedTrack);

        trainSchedule.addTrainDeparture(newDeparture);
      }

    /**
     * Searches for a train departure based on train number given by the user.
     */
    private void searchByTrainNumberFromInput() {
      System.out.println("Enter train number to search:");
      int trainNumber = Integer.parseInt(scanner.nextLine());

      TrainDeparture foundDeparture = trainSchedule.searchByTrainNumber(trainNumber);
      if (foundDeparture != null) {
        displayTrainDepartureDetails(foundDeparture);
      } else {
        System.out.println("Train departure not found.");
      }
    }

    /**
     * Searches for train departures based on destination given by the user.
     */
    private void searchByDestinationFromInput() {
      System.out.println("Enter destination to search:");
      String destination = scanner.nextLine();

      List<TrainDeparture> matchingDepartures = trainSchedule.searchByDestination(destination);
      if (!matchingDepartures.isEmpty()) {
        for (TrainDeparture departure : matchingDepartures) {
          displayTrainDepartureDetails(departure);
        }
      } else {
        System.out.println("No matching train departures found.");
      }
    }

    /**
     * Removes train departures scheduled before a specific time based on user input.
     */
    private void removeDeparturesBeforeTimeFromInput() {
      System.out.println("Enter time to remove departures before (HH:mm):");
      LocalTime time = LocalTime.parse(scanner.nextLine());

      trainSchedule.removeDeparturesBeforeTime(time);
      System.out.println("Departures before " + time + " removed.");
    }

    /**
     * Shows the details of a train departure.
     *
     * @param departure Train departure to display details for.
     */
    private void displayTrainDepartureDetails(TrainDeparture departure) {
      System.out.println("Train Departure found:");
      System.out.println("Train Number: " + departure.getTrainNumber());
      System.out.println("Line: " + departure.getLine());
      System.out.println("Destination: " + departure.getDestination());
      System.out.println("Track Number: " + departure.getTrackNumber());
      System.out.println("Departure Time: " + departure.getDepartureTime());
      System.out.println("Delay: " + departure.getDelay());
      System.out.println();
    }

    /**
     * Displays all train departures.
     */
    private void displayAllTrainDepartures() {
      initializer.initializeAndAddDepartures(trainSchedule);
      List<TrainDeparture> allDepartures = trainSchedule.getSortedTrainDepartures();
      if (!allDepartures.isEmpty()) {
        for (TrainDeparture departure : allDepartures) {
          displayTrainDepartureDetails(departure);
        }
      } else {
        System.out.println("No train departures available.");
      }
    }

    /**
     * Gets the users choice from the menu.
     *
     * @return The users choice as an int.
     */
    private int getChoiceFromUser() {
      int choice;
      while (true) {
        try {
          choice = Integer.parseInt(scanner.nextLine());
          break;
        } catch (NumberFormatException e) {
          System.out.println("Invalid input. Please enter a number.");
        }
      }
      return choice;
    }


    public void welcome() {
      System.out.println("-------------------------------");
      System.out.println("Welcome to Train Departure Menu");
      displayMenu();
      System.out.println("-------------------------------");
    }

    public void exit() {
      System.out.println("Exiting Train Departure Menu - Have a nice day :)");
    }}


