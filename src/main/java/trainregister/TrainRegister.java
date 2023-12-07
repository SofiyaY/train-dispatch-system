package trainregister;


import printer.TrainPrinter;
import traindeparture.TrainDeparture;
import java.util.Comparator;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

/**
 * The TrainRegister class manages a list of TrainDeparture objects and provides a
 * menu-driven interface for adding, searching, and removing train departure information.
 *
 * @author Sofiya Yasim Ibrahim Ali
 * @version 1.0 24. November 2023
 */
public class TrainRegister {
  private HashMap<Integer, TrainDeparture> trainDeparturesMap;
  private TrainPrinter departurePrinter;

  /**
   * Constructor for TrainRegister.
   * Initializes the train departures HashMap.
   * Initializes the departure printer.
   */
  public TrainRegister() {
    trainDeparturesMap = new HashMap<>();
    departurePrinter = new TrainPrinter();
  }

  /**
   * Adds a train departure to the list of train departures.
   * If a train departure with the same train number already exists, it will not be added.
   * @param departure
   */
  public void addTrainDeparture(TrainDeparture departure) {
    if (!trainDeparturesMap.containsKey(departure.getTrainNumber())) {
      trainDeparturesMap.put(departure.getTrainNumber(), departure);
    } else {
      departurePrinter.printSameTrainNumberExists();
    }
  }

  /**
   * Retrieves the list of all train departures.
   * @param trainNumber The train number to search for.
   * @return List of all TrainDeparture objects.
   */
  public TrainDeparture searchByTrainNumber(int trainNumber) {
    return trainDeparturesMap.getOrDefault(trainNumber, null);
  }

  /**
   * Searches for train departures based on destination.
   * @param destination The destination to search for.
   * @return List of matching TrainDeparture objects.
   */
  public List<TrainDeparture> searchByDestination(String destination) {
    List<TrainDeparture> matchingDepartures = new ArrayList<>();
    for (TrainDeparture departure : trainDeparturesMap.values()) {
      if (departure.getDestination().equalsIgnoreCase(destination)) {
        matchingDepartures.add(departure);
      }
    }
    return matchingDepartures;
  }


  /**
    * This method retrieves the list of all train departures.
   * @return List of all TrainDeparture objects.
    */
  public List<TrainDeparture> getSortedTrainDepartures() {
    List<TrainDeparture> sortedDepartures = new ArrayList<>(trainDeparturesMap.values());
    sortedDepartures.sort(Comparator.comparing(TrainDeparture::getDepartureTime));
    return sortedDepartures;
  }


  /**
   * This method assigns the track to the TrainDeparture by using trainNumber
   * @param trainNumber
   * @param trackNumber
   */
  public void assignTrackToDeparture(int trainNumber, int trackNumber) {
    TrainDeparture departure = trainDeparturesMap.get(trainNumber);
    if (departure != null) {
      departure.setTrackNumber(trackNumber);
    } else {
      departurePrinter.printTrainDepartureNotFound();
    }
  }

  /**
   * This method adds a delay to the TrainDeparture
   * @param trainNumber
   * @param delay
   */

  public void addDelayToDeparture(int trainNumber, LocalTime delay) {
    TrainDeparture departure = trainDeparturesMap.get(trainNumber);
    if (departure != null) {
      departure.setDelay(delay);
    } else {
      departurePrinter.printTrainDepartureNotFound();
    }
  }




}

