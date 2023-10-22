package traindeparture;

import java.time.LocalTime;

/**
 * This class represents train departures and provides methods to manage train schedules. The train
 * departure is represented by a train number, tracks, destination, and departure time.
 */
public class TrainDeparture {

  private final String trainNumber;
  private final String tracks;
  private final String destination;
  private final LocalTime departureTime;

  // constructor

  /**
   * This is the constructor for the TrainDeparture class. It takes a specified train number,
   * tracks, destination, and departure time. The train number, tracks, and destination cannot be
   * changed after the train departure has been created.
   *
   * @param trainNumber   The train number is represented by a String
   * @param tracks        The tracks are represented by a String
   * @param destination   The destination is represented by a String
   * @param departureTime The departure time is represented by LocalTime
   */
  public TrainDeparture(String trainNumber, String tracks, String destination,
      LocalTime departureTime) {
    this.trainNumber = trainNumber;
    this.tracks = tracks;
    this.destination = destination;
    this.departureTime = departureTime;
  }

  /**
   * Get the train number.
   *
   * @return The train number as a String.
   */
  public String getTrainNumber() {
    return trainNumber;
  }

  /**
   * Get the tracks.
   *
   * @return The tracks as a String.
   */
  public String getTracks() {
    return tracks;
  }

  /**
   * Get the destination.
   *
   * @return The destination as a String.
   */
  public String getDestination() {
    return destination;
  }

  /**
   * Get the departure time.
   *
   * @return The departure time as a LocalTime.
   */
  public LocalTime getDepartureTime() {
    return departureTime;
  }



}
