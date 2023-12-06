/**
 * The TrainSchedule class manages a list of TrainDeparture objects
 * and provides a menu-driven interface
 * for adding, searching, and manipulating train departure information.
 */
package trainschedule;
import java.util.Comparator;
import printer.TrainDeparturePrinter;
import traindeparture.TrainDeparture;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.HashMap;

/**
 * TrainSchedule class manages train departures including add, search, and remove train departures based on different criteria.
 */
public class TrainSchedule {
  private HashMap<Integer, TrainDeparture> trainDeparturesMap;
  private TrainDeparturePrinter departurePrinter;

  /**
   * Constructor for TrainSchedule.
   * Initializes the train departures HashMap.
   */
  public TrainSchedule() {
    trainDeparturesMap = new HashMap<>();
    departurePrinter = new TrainDeparturePrinter();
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
   * Removes train departures scheduled before a specific time.
   *
   * @param time Time threshold to remove departures before.
   */
  public void removeDeparturesBeforeTime(LocalTime time) {
    Iterator<TrainDeparture> iterator = trainDeparturesMap.values().iterator();
    while (iterator.hasNext()) {
      TrainDeparture departure = iterator.next();
      if (departure.getDepartureTime().isBefore(time)) {
        iterator.remove();
      }
    }
  }


  /**
    * Retrieves the list of all train departures.
   * @return List of all TrainDeparture objects.
    */
  public List<TrainDeparture> getSortedTrainDepartures() {
    List<TrainDeparture> sortedDepartures = new ArrayList<>(trainDeparturesMap.values());
    sortedDepartures.sort(Comparator.comparing(TrainDeparture::getDepartureTime));
    return sortedDepartures;
  }
}

