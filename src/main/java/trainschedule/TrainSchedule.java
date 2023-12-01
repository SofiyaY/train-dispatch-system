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

/**
 * TrainSchedule class manages train departures including addition, search, and removal based on different criteria.
 */
public class TrainSchedule {
  private List<TrainDeparture> trainDepartures;

  /**
   * Constructs a TrainSchedule object with an empty list of TrainDeparture objects.
   */
  public TrainSchedule() {
    trainDepartures = new ArrayList<>();
  }

  /**
   * Adds a train departure to the schedule if it doesn't already exist.
   *
   * @param departure TrainDeparture object to be added.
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
   * Searches for a train departure by train number.
   *
   * @param trainNumber Train number to search for.
   * @return TrainDeparture object if found, otherwise null.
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
   * Searches for train departures with a specific destination.
   *
   * @param destination Destination to search for.
   * @return List of TrainDeparture objects matching the destination.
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
   * Removes train departures scheduled before a specific time.
   *
   * @param time Time threshold to remove departures before.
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
   * Retrieves the list of all train departures.
   *
   * @return List of all TrainDeparture objects.
   */
  public List<TrainDeparture> getTrainDepartures() {
    return trainDepartures;
  }
}

