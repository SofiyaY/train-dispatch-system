package traindeparture;
import java.time.LocalTime;


public class TrainDepartureUI {
  public void init() {

    // This method is empty because it is not needed for this class, for the moment.



  }
  public void start() {
    TrainDeparture departure1 = new TrainDeparture(1, "A", "Trondheim", LocalTime.of(12, 0));
    TrainDeparture departure2 = new TrainDeparture(2, "B", "Oslo", LocalTime.of(12, 5));
    TrainDeparture departure3 = new TrainDeparture(3, "C", "Bergen", LocalTime.of(12, 10));

    printTrainDepartureDetails(departure1);
    printTrainDepartureDetails(departure2);
    printTrainDepartureDetails(departure3);




  }
  private void printTrainDepartureDetails(TrainDeparture departure) {
    System.out.println("Train Departure Details");
    System.out.println("Train Number: " + departure.getTrainNumber());
    System.out.println("Tracks: " + departure.getTracks());
    System.out.println("Destination: " + departure.getDestination());
    System.out.println("Departure Time: " + departure.getDepartureTime());
    System.out.println();

  }

}
