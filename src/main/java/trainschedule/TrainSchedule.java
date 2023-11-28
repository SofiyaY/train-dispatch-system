/**
 * The TrainSchedule class manages a list of TrainDeparture objects and provides a menu-driven interface
 * for adding, searching, and manipulating train departure information.
 */
package trainschedule;

import traindeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class TrainSchedule {
  private List<TrainDeparture> trainDepartures;

  /**
   * Constructs a TrainSchedule object with an empty list of TrainDeparture objects.
   */
  public TrainSchedule() {
    trainDepartures = new ArrayList<>();
  }

  /**
   * Displays the menu and handles user interaction for managing train departure information.
   */
  public void showMenu() {
    Scanner scanner = new Scanner(System.in);
    int choice = 0;

    while (choice != 6) {
      System.out.println("\nTrain Schedule Menu:");
      System.out.println("1. Add Train Departure");
      System.out.println("2. Search by Train Number");
      System.out.println("3. Search by Destination");
      System.out.println("4. Remove Departures Before Time");
      System.out.println("5. Get All Departures Sorted by Departure Time");
      System.out.println("6. Exit");
      System.out.print("Enter your choice: ");

      try {
        choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
          case 1:
            addTrainDepartureFromInput(scanner);
            break;
          case 2:
            searchByTrainNumberFromInput(scanner);
            break;
          case 3:
            searchByDestinationFromInput(scanner);
            break;
          case 4:
            removeDeparturesBeforeTimeFromInput(scanner);
            break;
          case 5:
            getAllSortedByDepartureTime();
            break;
          case 6:
            System.out.println("Exiting Train Schedule Menu.");
            break;
          default:
            System.out.println("Invalid choice. Please enter a valid option.");
            break;
        }
      } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a number.");
      }
    }
  }


  /**
   * Adds a train departure to the schedule based on user input.
   *
   * @param scanner The Scanner object for user input.
   */
  private void addTrainDepartureFromInput(Scanner scanner) {
    System.out.println("Enter train number:");
    int trainNumber = scanner.nextInt();
    scanner.nextLine(); // Consume newline

    System.out.println("Enter line:");
    String line = scanner.nextLine();

    System.out.println("Enter destination:");
    String destination = scanner.nextLine();

    System.out.println("Enter track number:");
    String trackNumber = scanner.nextLine();

    System.out.println("Enter departure time (HH:mm):");
    LocalTime departureTime;
    try {
      departureTime = LocalTime.parse(scanner.nextLine());
    } catch (Exception e) {
      System.out.println("Invalid time format. Use HH:mm format.");
      return;
    }

    System.out.println("Enter delay time (HH:mm):");
    LocalTime delay;
    try {
      delay = LocalTime.parse(scanner.nextLine());
    } catch (Exception e) {
      System.out.println("Invalid time format for delay. Use HH:mm format.");
      return;
    }

    TrainDeparture newDeparture = new TrainDeparture(trainNumber, line, destination, trackNumber, departureTime,
        delay);
    addTrainDeparture(newDeparture);
  }

  /**
   * Søker etter et togavreise basert på tognummer gitt av brukeren.
   *
   * @param scanner Skannerobjektet for brukerinput.
   */
  private void searchByTrainNumberFromInput(Scanner scanner) {
    System.out.println("Enter train number to search:");
    int trainNumber = scanner.nextInt();
    scanner.nextLine(); // Consume newline

    TrainDeparture foundDeparture = searchByTrainNumber(trainNumber);
    if (foundDeparture != null) {
      System.out.println("Train departure found:");
      System.out.println("Train Number: " + foundDeparture.getTrainNumber());
      System.out.println("Line: " + foundDeparture.getLine());
      System.out.println("Destination: " + foundDeparture.getDestination());
      System.out.println("TrackNumber: " + foundDeparture.getTrackNumber());
      System.out.println("Departure Time: " + foundDeparture.getDepartureTime());
      System.out.println("Delay: " + foundDeparture.getDelay());
    } else {
      System.out.println("Train departure not found.");
    }
  }

  /**
   * Søker etter togavganger med en gitt destinasjon basert på brukerinput.
   *
   * @param scanner Skannerobjektet for brukerinput.
   */
  private void searchByDestinationFromInput(Scanner scanner) {
    System.out.println("Enter destination to search:");
    String destination = scanner.nextLine();

    List<TrainDeparture> matchingDepartures = searchByDestination(destination);
    if (!matchingDepartures.isEmpty()) {
      System.out.println("Matching train departures:");
      for (TrainDeparture departure : matchingDepartures) {
        System.out.println(departure);
      }
    } else {
      System.out.println("No matching train departures found.");
    }
  }

  /**
   * Fjerner togavganger før et angitt tidspunkt basert på brukerinput.
   *
   * @param scanner Skannerobjektet for brukerinput.
   */
  private void removeDeparturesBeforeTimeFromInput(Scanner scanner) {
    System.out.println("Enter time to remove departures before (HH:mm):");
    LocalTime time;
    try {
      time = LocalTime.parse(scanner.nextLine());
    } catch (Exception e) {
      System.out.println("Invalid time format. Use HH:mm format.");
      return;
    }

    removeDeparturesBeforeTime(time);
    System.out.println("Departures before " + time + " removed.");
  }

  /**
   * Legger til en ny togavgang i listen over avganger hvis den ikke allerede finnes der.
   *
   * @param departure Togavgangen som skal legges til.
   */
  public void addTrainDeparture(TrainDeparture departure) {
    if (!trainDepartures.contains(departure)) {
      trainDepartures.add(departure);
      System.out.println("Train Departure added successfully.");
    } else {
      System.out.println("Train Departure already exists.");
    }
  }

  /**
   * Søker etter et togavgang basert på angitt tognummer.
   *
   * @param trainNumber Tognummeret som brukes til å søke etter en avgang.
   * @return TrainDeparture-objektet som svarer til det angitte tognummeret, hvis det finnes; ellers null.
   */
  public TrainDeparture searchByTrainNumber(int trainNumber) {
    for (TrainDeparture departure : trainDepartures) {
      if (departure.getTrainNumber() == trainNumber) {
        return departure;
      }
    }
    return null;
  }

  /**
   * Søker etter togavganger med en spesifikk destinasjon.
   *
   * @param destination Destinasjonen som brukes til å finne avganger.
   * @return En liste over TrainDeparture-objekter som har den angitte destinasjonen.
   */
  public List<TrainDeparture> searchByDestination(String destination) {
    List<TrainDeparture> matchingDepartures = new ArrayList<>();
    for (TrainDeparture departure : trainDepartures) {
      if (departure.getDestination().equalsIgnoreCase(destination)) {
        matchingDepartures.add(departure);
      }
    }
    return matchingDepartures;
  }

  /**
   * Fjerner alle togavganger som har avgang før et angitt tidspunkt.
   *
   * @param time Tidspunktet som brukes til å fjerne avganger før dette tidspunktet.
   */
  public void removeDeparturesBeforeTime(LocalTime time) {
    Iterator<TrainDeparture> iterator = trainDepartures.iterator();
    while (iterator.hasNext()) {
      TrainDeparture departure = iterator.next();
      if (departure.getDepartureTime().isBefore(time)) {
        iterator.remove();
      }
    }
  }

  /**
   * Henter alle togavganger sortert etter avgangstid.
   */
  public void getAllSortedByDepartureTime() {
    List<TrainDeparture> sortedDepartures = new ArrayList<>(trainDepartures);
    sortedDepartures.sort((departure1, departure2) ->
        departure1.getDepartureTime().compareTo(departure2.getDepartureTime()));

    System.out.println("All Departures sorted by Departure Time:");
    for (TrainDeparture departure : sortedDepartures) {
      System.out.println(departure);
    }
  }
}

