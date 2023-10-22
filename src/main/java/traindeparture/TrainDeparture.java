package traindeparture;
import java.time.LocalTime;

// this class represents train departures and provides methods to manage train schedules.
// The train departure is represented by a train number, tracks, a destination, and a departure time.
// It should not be possible to change the train number, tracks, or destination after the train departure has been created.
// The train number is represented by a String
// The destination is represented by a String
// The departure time is represented by LocalTime


public class TrainDeparture {
    private String trainNumber;
    private String tracks;
    private String destination;
    private LocalTime departureTime;

    // constructor
    public TrainDeparture(String trainNumber, String tracks, String destination, LocalTime departureTime) {
        this.trainNumber = trainNumber;
        this.tracks = tracks;
        this.destination = destination;
        this.departureTime = departureTime;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public String getTracks() {
        return tracks;
    }

    public String getDestination() {
        return destination;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }


}
