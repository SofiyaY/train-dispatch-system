package trainregister;

import printer.TrainDeparturePrinter;
import utility.InputHandler;
import traindeparture.TrainDepartureUI;
import traindeparture.TrainDeparture;

import java.time.LocalTime;
import java.util.List;

  /**
   * TrainManager class manages the user interface for the train schedule.
   * This class interacts with TrainManager by displaying a menu and reading user input.
   * This class manages the program flow for the train schedule.
   *
   * @author Sofiya Yasim Ibrahim Ali
   * @version 1.0 24. November 2023
   */
  public class TrainManager {

    /**
     * Fields for Trainmanager.
     * Initializes the train schedule, input handler, scanner and departure printer.
     * Initializes the initializer for the already existing train departures.
     * Initializes the current time.
     */
    private TrainDepartureUI initializer;
    private TrainRegister register;
    private InputHandler inputHandler;
    private TrainDeparturePrinter departurePrinter;
    private LocalTime currentTime;

    /**
     * Constructor for TrainManager.
     * Initializes the train schedule, input handler, scanner and departure printer.
     * Initializes the initializer for the already existing train departures.
     * Initializes the current time.
     */
    public TrainManager() {
      register = new TrainRegister();
      inputHandler = new InputHandler();
      initializer = new TrainDepartureUI();
      initializer.initializeAndAddDepartures(register);
      departurePrinter = new TrainDeparturePrinter();
      currentTime = LocalTime.now();
    }

    /**
     * Starts the train schedule app and displays the menu.
     */
    public void start() {
      welcome();
      int choice = 0;
      while (choice != 9) { // Oppdatert antall valg
        displayMenu();
        choice = inputHandler.readIntegerInput();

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
            assignTrackToDepartureFromInput(); // Nytt valg for å tildele spor
            break;
          case 7:
            addDelayToDepartureFromInput(); // Nytt valg for å legge til forsinkelse
            break;
          case 8:
            updateClock(); // Nytt valg for å oppdatere klokken
            break;
          case 9:
            exit();
            break;
          default:
            departurePrinter.printInvalidChoiceMessage();
            break;
        }
      }
      inputHandler.closeScanners();
    }

    /**
     * Displays the menu for the train schedule.
     */
    public void displayMenu() {
     departurePrinter.printMenu();
    }

    /**
     * Adds a new train departure based on user input.
     */
      private void addTrainDepartureFromInput() {
        departurePrinter.printEnterTrainNumber();
        int trainNumber = inputHandler.readIntegerInput();

        departurePrinter.printEnterLine();
        String line = inputHandler.readStringInput();

        departurePrinter.printEnterDestination();
        String destination = inputHandler.readStringInput();

        departurePrinter.printAddWithoutTrack();
        departurePrinter.printAddWithTrack();

        int trackNumber = -1;
        int userChoice = inputHandler.readIntegerInput();

        if (userChoice == 1) {

          trackNumber = -1;
        } else if (userChoice == 2) {

          departurePrinter.printEnterTrackNumber();
          trackNumber = inputHandler.readIntegerInput();
        } else {
          departurePrinter.printInvalidChoiceMessage();
          return;
        }

        departurePrinter.printEnterDepartureTime();
        LocalTime departureTime = LocalTime.parse(inputHandler.readLocalTimeInput());

        departurePrinter.printEnterDelayTime();
        LocalTime delay = LocalTime.parse(inputHandler.readLocalTimeInput());

        TrainDeparture newDeparture = new TrainDeparture(trainNumber, line, destination, trackNumber, departureTime, delay);
        register.addTrainDeparture(newDeparture);
      }

    /**
     * Searches for a train departure based on train number given by the user.
     */
    private void searchByTrainNumberFromInput() {
      departurePrinter.printEnterTrainNumberToSearch();
      int trainNumber = inputHandler.readIntegerInput();

      TrainDeparture foundDeparture = register.searchByTrainNumber(trainNumber);
      if (foundDeparture != null) {
        displayTrainDepartureDetails(foundDeparture);
      } else {
        departurePrinter.printTrainDepartureNotFound();
      }
    }

    /**
     * Searches for train departures based on destination given by the user.
     */
    private void searchByDestinationFromInput() {
      departurePrinter.printEnterDestinationToSearch();
      String destination = inputHandler.readStringInput();

      List<TrainDeparture> matchingDepartures = register.searchByDestination(destination);
      if (!matchingDepartures.isEmpty()) {
        for (TrainDeparture departure : matchingDepartures) {
          displayTrainDepartureDetails(departure);
        }
      } else {
        departurePrinter.printNoMatchingDepartures();
      }
    }

    /**
     * Removes train departures scheduled before a specific time based on user input.
     */
    private void removeDeparturesBeforeTimeFromInput() {
      departurePrinter.printEnterTimeToRemoveDepartures();
      LocalTime time = LocalTime.parse(inputHandler.readStringInput());

      register.removeDeparturesBeforeTime(time);
      departurePrinter.printDeparturesRemoved(time);
    }

    /**
     * Shows the details of a train departure.
     *
     * @param departure Train departure to display details for.
     */
    private void displayTrainDepartureDetails(TrainDeparture departure) {
      departurePrinter.printTrainDepartureDetails(departure);
    }

    /**
     * Displays the already existing train departures.
     * Including the ones that have been added by the user.
     * If no train departures exist, a message is displayed.
     * If train departures exist, the details of each train departure is displayed.
     */
    private void displayAllTrainDepartures() {
      List<TrainDeparture> allDepartures = register.getSortedTrainDepartures();
      if (!allDepartures.isEmpty()) {
        for (TrainDeparture departure : allDepartures) {
          displayTrainDepartureDetails(departure);
        }
      } else {
        departurePrinter.printNoDeparturesAvailable();
      }
    }


    public void updateClock() {
      departurePrinter.printEnterNewClockTime();
      LocalTime newTime = LocalTime.parse(inputHandler.readLocalTimeInput());

      if (newTime.isAfter(currentTime)) {
        currentTime = newTime;
        departurePrinter.printClockUpdated(newTime);
      } else {
        departurePrinter.printInvalidClockTime();
      }
    }

    public void assignTrackToDepartureFromInput() {
      departurePrinter.printEnterTrainNumberToAssignTrack();
      int trainNumber = inputHandler.readIntegerInput();

      departurePrinter.printEnterTrackNumber();
      int trackNumber = inputHandler.readIntegerInput();

      register.assignTrackToDeparture(trainNumber, trackNumber);
    }

    public void addDelayToDepartureFromInput() {
      departurePrinter.printEnterTrainNumberToAddDelay();
      int trainNumber = inputHandler.readIntegerInput();

      departurePrinter.printEnterDelayTime();
      LocalTime delay = LocalTime.parse(inputHandler.readLocalTimeInput());

      register.addDelayToDeparture(trainNumber, delay);
    }
    /**
     * Displays a welcome message for the train schedule before displaying the menu.
     */
    public void welcome() {
      departurePrinter.printWelcomeMessage();
    }

    /**
     * Displays a goodbye message for the train schedule before exiting the program.
     */
    public void exit() {
      departurePrinter.printExitMessage();
    }
  }


