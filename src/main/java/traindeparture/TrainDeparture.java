package traindeparture;

import java.time.LocalTime;
import java.util.ArrayList;

/**
 * This class represents train departures and provides methods to manage train schedules. The train
 * departure is represented by a train number, tracks, destination, and departure time.
 */
public class TrainDeparture {

  private int trainNumber;
  private static ArrayList<Integer> existingTrainNumber = new ArrayList<>();
  private boolean isValid = true;
  private String tracks;
  private String destination;
  private LocalTime departureTime;

  // constructor

  /**
   * This is the constructor for the TrainDeparture class. It takes a specified train number,
   * tracks, destination, and departure time.
   *
   * @param trainNumber   The train number is represented by a String
   * @param tracks        The tracks are represented by a String
   * @param destination   The destination is represented by a String
   * @param departureTime The departure time is represented by LocalTime
   */
  public TrainDeparture(int trainNumber, String tracks, String destination,
      LocalTime departureTime) {
    this.setTrainNumber(trainNumber);
    this.setTracks(tracks);
    this.setDestination(destination);
    this.setDepartureTime(departureTime);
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

  /**
   * Setters.
   */

  /**
   * Set the train number.
   *
   * @param trainNumber The train number as a String.
   */

  public void setTrainNumber(int trainNumber) {
    if(trainNumber > 0 && !existingTrainNumber.contains(trainNumber))
    {
      this.trainNumber = trainNumber;
      existingTrainNumber.add(trainNumber);
    }
    else {
      isValid = false;
      this.trainNumber = 0;
    }
  }
  public boolean getIsValid() {
    return isValid;
  }

  /**
   * Set the tracks.
   *
   * @param tracks The tracks as a String.
   */
  public void setTracks(String tracks) {
    this.tracks = tracks;
  }

  /**
   * Set the destination.
   *
   * @param destination The destination as a String.
   */

  public void setDestination(String destination) {
    this.destination = destination;
  }

  /**
   * Set the departure time.
   *
   * @param departureTime The departure time as a LocalTime.
   */
  public void setDepartureTime(LocalTime departureTime) {
    this.departureTime = departureTime;
  }




}
