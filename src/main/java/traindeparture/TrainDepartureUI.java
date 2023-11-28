package traindeparture;
import java.time.LocalTime;



public class TrainDepartureUI {

  public void start() {
    TrainDeparture departure1 = new TrainDeparture(1, "Platform 1", "Oslo", "S3456", LocalTime.of(12, 0), LocalTime.of(0, 15));
    TrainDeparture departure2 = new TrainDeparture(2, "Platform 2", "Trondheim", "S3457", LocalTime.of(12, 0), LocalTime.of(0, 15));
    TrainDeparture departure3 = new TrainDeparture(3, "Platform 3", "Bergen", "S3458", LocalTime.of(12, 0), LocalTime.of(0, 15));
    TrainDeparture departure4 = new TrainDeparture(4, "Platform 4", "Stavanger", "S3459", LocalTime.of(12, 0), LocalTime.of(0, 15));

    init(departure1);
    init(departure2);
    init(departure3);
    init(departure4);
  }

  private void init(TrainDeparture departure) {
    System.out.println("Train Departure Details");
    System.out.println("Train Number: " + departure.getTrainNumber());
    System.out.println("Line: " + departure.getLine());
    System.out.println("Destination: " + departure.getDestination());
    System.out.println("TrackNumber: " + departure.getTrackNumber());
    System.out.println("Departure Time: " + departure.getDepartureTime());
    System.out.println("Delay: " + departure.getDelay());
    System.out.println();
  }


}
