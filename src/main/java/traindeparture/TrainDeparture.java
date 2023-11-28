package traindeparture;

import java.time.LocalTime;


/**
 * This class represents train departures and provides methods to manage train schedules. The train
 * departure is represented by a train number, tracks, destination, and departure time.
 */
public class TrainDeparture {

  private int trainNumber;

  private String line;
  private String destination;

  private String trackNumber;
  private LocalTime departureTime;
  private LocalTime delay;
  private boolean isValid = true;


  // constructor

  /**
   * This is the constructor for the TrainDeparture class. It takes a specified train number,
   * tracks, destination, and departure time.
   *
   * @param trainNumber   The train number is represented by a String
   * @param line          The line is represented by a String
   * @param destination   The destination is represented by a String
   * @param trackNumber       The tracks are represented by a String
   * @param departureTime The departure time is represented by LocalTime
   * @param delay         The delay time is represented by LocalTime
   */
  public TrainDeparture(int trainNumber, String line, String destination, String trackNumber,
      LocalTime departureTime, LocalTime delay) {
    setTrainNumber(trainNumber);
    setLine(line);
    setDestination(destination);
    setTrackNumber(trackNumber);
    setDepartureTime(departureTime);
    setDelay(delay);
  }

  /**
   * Getters
   */

  /**
   * Get the train number.
   *
   * @return The train number as a String.
   */
  public int getTrainNumber() {
    return trainNumber;
  }

/**
   * Get the tracks.
   *
   * @return The tracks as a String.
   */
  public String getLine() {
    return line;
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
   * Get the tracks.
   *
   * @return The tracks as a String.
   */
  public String getTrackNumber() {
    return trackNumber;
  }

  /**
   * Get the departure time.
   *
   * @return The departure time as a LocalTime.
   */
  public LocalTime getDepartureTime() {
    return departureTime;
  }

  /**
   * Get the delay time.
   * @return The delay time as a LocalTime.
   */
  public LocalTime getDelay() {
    return delay;
  }

  /**
   * Setters.
   */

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
  public void setTrackNumber(String trackNumber) {
    if (trackNumber != null) {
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
   * @param delay The delay time as a LocalTime.
   */

  public void setDelay(LocalTime delay) {
    this.delay = delay;
  }

  public void addDelay(LocalTime additionalDelay) {
    delay = delay.plusHours(additionalDelay.getHour()).plusMinutes(additionalDelay.getMinute());
  }

  public void assignTrack(String trackNumber) {
    this.trackNumber = trackNumber;
  }



}
