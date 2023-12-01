package trainschedule;

import traindeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.Scanner;
import java.util.List;

  /**
   * TrainScheduleUI interagerer med TrainSchedule ved å vise en meny og lese brukerinput.
   * Denne klassen administrerer programflyten for togplanen.
   *
   * @author Sofiya Yasim Ibrahim Ali
   * @version 1.0
   */
  public class TrainScheduleUI {
    private InitializeTrainDeparture initializer;
    private TrainSchedule trainSchedule;
    private Scanner scanner;

    /**
     * Oppretter en TrainScheduleUI-instans og initialiserer TrainSchedule og Scanner.
     */
    public TrainScheduleUI() {
      trainSchedule = new TrainSchedule();
      scanner = new Scanner(System.in);
      initializer = new InitializeTrainDeparture();
    }

    /**
     * Starter togplanapplikasjonen og viser hovedmenyen for brukerinteraksjon.
     */
    public void start() {
      initializer.initializeAndAddDepartures(trainSchedule);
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
            System.out.println("Exiting Train Schedule Menu.");
            break;
          default:
            System.out.println("Invalid choice. Please enter a valid option.");
            break;
        }
      }
    }

    /**
     * Viser hovedmenyen for togplanapplikasjonen.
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
     * Legger til en togavgang basert på brukerinput.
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
      trainSchedule.addTrainDeparture(newDeparture);
    }

    /**
     * Søker etter togavgang basert på tognummer gitt av brukeren.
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
     * Søker etter togavganger med en gitt destinasjon basert på brukerinput.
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
     * Fjerner togavganger før et angitt tidspunkt basert på brukerinput.
     */
    private void removeDeparturesBeforeTimeFromInput() {
      System.out.println("Enter time to remove departures before (HH:mm):");
      LocalTime time = LocalTime.parse(scanner.nextLine());

      trainSchedule.removeDeparturesBeforeTime(time);
      System.out.println("Departures before " + time + " removed.");
    }

    /**
     * Viser detaljer om en gitt togavgang.
     *
     * @param departure TrainDeparture-objektet som skal vises.
     */
    private void displayTrainDepartureDetails(TrainDeparture departure) {
      System.out.println("Train Departure found:");
      System.out.println("Train Number: " + departure.getTrainNumber());
      System.out.println("Line: " + departure.getLine());
      System.out.println("Destination: " + departure.getDestination());
      System.out.println("Track Number: " + departure.getTrackNumber());
      System.out.println("Departure Time: " + departure.getDepartureTime());
      System.out.println("Delay: " + departure.getDelay());
    }

    /**
     * Viser alle togavganger.
     */
    private void displayAllTrainDepartures() {
      List<TrainDeparture> allDepartures = trainSchedule.getTrainDepartures();
      if (!allDepartures.isEmpty()) {
        for (TrainDeparture departure : allDepartures) {
          displayTrainDepartureDetails(departure);
        }
      } else {
        System.out.println("No train departures available.");
      }
    }

    /**
     * Henter brukerens valg fra menyen.
     *
     * @return Brukerens valg som en heltallig verdi.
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
  }



