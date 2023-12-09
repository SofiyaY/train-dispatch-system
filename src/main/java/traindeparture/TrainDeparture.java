package traindeparture;

import java.time.LocalTime;


/**
 * This class represents train departures and provides methods to manage train schedules.
 * The train departure is represented by a train number, tracks, destination, and departure time.
 *
 * @author Sofiya Yasim Ibrahim Ali
 * @version 1.0
 * @since 06.10.2023
 */
public class TrainDeparture {

  /**
   * Fields for the TrainDeparture class include train number, tracks, destination,
   * departure time, delay, and station.
   * These are going to be used to create a train departure.
   * isValid is used to check if the different fields are valid.
   */
  private int trainNumber;
  private String line;
  private String destination;
  private int trackNumber;
  private LocalTime departureTime;
  private LocalTime delay;
  private boolean isValid = true;
  private final String station = "Stjørdal stasjon";


  // constructor

  /**
   * This is the constructor for the TrainDeparture class. It takes a specified train number,
   * tracks, destination, and departure time.
   *
   * @param trainNumber   The train number is represented by a String
   * @param line          The line is represented by a String
   * @param destination   The destination is represented by a String
   * @param trackNumber   The tracks are represented by a String
   * @param departureTime The departure time is represented by LocalTime
   * @param delay         The delay time is represented by LocalTime
   */
  public TrainDeparture(int trainNumber, String line, String destination, int trackNumber,
      LocalTime departureTime, LocalTime delay) {
    setTrainNumber(trainNumber);
    setLine(line);
    setDestination(destination);
    setTrackNumber(trackNumber);
    setDepartureTime(departureTime);
    setDelay(delay);
  }

  /**
   * This method checks if the different fields are valid.
   *
   * @return isValid as a boolean.
   */
  public boolean isValid() {
    return isValid;
  }

  /**
   * Get the train number.
   *
   * @return train number as a String.
   */
  public int getTrainNumber() {
    return trainNumber;
  }

  /**
   * Get the tracks.
   *
   * @return tracks as a String.
   */
  public String getLine() {
    return line;
  }

  /**
   * Get the destination.
   *
   * @return destination as a String.
   */
  public String getDestination() {
    return destination;
  }

  /**
   * Get the tracks.
   *
   * @return tracks as a String.
   */
  public int getTrackNumber() {
    return trackNumber;
  }

  /**
   * Get the departure time.
   *
   * @return departure time as a LocalTime.
   */
  public LocalTime getDepartureTime() {
    return departureTime;
  }

  /**
   * Get the delay time.
   *
   * @return delay time as a LocalTime.
   */
  public LocalTime getDelay() {
    return delay;
  }

  /**
   * Get the permanent station.
   *
   * @return station as a String.
   */
  public String getStation() {
    return station;
  }

  /**
   * Set the train number.
   *
   * @param trainNumber The train number as a String.
   */

  public void setTrainNumber(int trainNumber) {
    if (trainNumber > 0) {
      this.trainNumber = trainNumber;
    } else {
      isValid = false;
    }
  }

  /**
   * Set the tracks.
   *
   * @param line The line as a String.
   */
  public void setLine(String line) {
    if (line != null) {
      this.line = line;
    } else {
      isValid = false;
    }
  }


  /**
   * Set the destination.
   *
   * @param destination The destination as a String.
   */

  public void setDestination(String destination) {
    if (destination != null) {
      this.destination = destination;
    } else {
      isValid = false;
    }
  }

  /**
   * Set the tracks.
   *
   * @param trackNumber The trackNumber as a String.
   */
  public void setTrackNumber(int trackNumber) {
    if (trackNumber != 0) {
      this.trackNumber = trackNumber;
    } else {
      isValid = false;
    }
  }

  /**
   * Set the departure time.
   *
   * @param departureTime The departure time as a LocalTime.
   */
  public void setDepartureTime(LocalTime departureTime) {
    if (departureTime != null) {
      this.departureTime = departureTime;
    } else {
      isValid = false;
    }
  }

  /**
   * Set the delay time.
   *
   * @param delay The delay time as a LocalTime.
   */

  public void setDelay(LocalTime delay) {
    if (delay != null) {
      this.delay = delay;
    } else {
      isValid = false;
    }
  }


}
