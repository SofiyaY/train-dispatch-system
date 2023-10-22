package traindeparture;
import java.time.LocalTime;

/**
 * This class represents train departures and provides methods to manage train schedules.
 * The train departure is represented by a train number, tracks, a destination, and a departure time.
 */
public class TrainDeparture {
    private String trainNumber;
    private String tracks;
    private String destination;
    private LocalTime departureTime;

    // constructor

  /**
   * This is the constructor for the TrainDeparture class.
   * It takes a specified train number, tracks, destination, and departure time.
   * The train number, tracks, and destination cannot be changed after the train departure has been created.
   * @param trainNumber The train number is represented by a String
   * @param tracks The tracks are represented by a String
   * @param destination The destination is represented by a String
   * @param departureTime The departure time is represented by LocalTime
   */
    public TrainDeparture(String trainNumber, String tracks, String destination, LocalTime departureTime) {
        this.trainNumber = trainNumber;
        this.tracks = tracks;
        this.destination = destination;
        this.departureTime = departureTime;
    }

    /**
     * This method returns the train number.
     * @return trainNumber as a String
     */
    public String getTrainNumber() {
        return trainNumber;
    }

    /**
     * This method returns the tracks.
     * @return tracks as a String
     */
    public String getTracks() {
        return tracks;
    }

    /**
     * This method returns the destination.
     * @return destination as a String
     */
    public String getDestination() {
        return destination;
    }

    /**
     * This method returns the departure time.
     * @return departureTime as a LocalTime
     */
    public LocalTime getDepartureTime() {
        return departureTime;
    }


}
