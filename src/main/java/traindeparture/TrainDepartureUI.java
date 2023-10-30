package traindeparture;
import java.time.LocalTime;
import javax.print.attribute.standard.Destination;


public class TrainDepartureUI {

  public void start() {
    //Destinasjon skjf = Destinasjon.banan;
    TrainDeparture departure1 = new TrainDeparture(1, "A", "Trondheim", LocalTime.of(12, 0));
    TrainDeparture departure2 = new TrainDeparture(2, "B", "Oslo", LocalTime.of(12, 5));
    TrainDeparture departure3 = new TrainDeparture(3, "C", "Bergen", LocalTime.of(12, 10));
    TrainDeparture departure4 = new TrainDeparture(4, "D", "Stavanger", LocalTime.of(12, 15));

    init(departure1);
    if (departure1.getIsValid()){
      System.out.println("The trainNumber is valid.");
    }
    init(departure2);
    init(departure3);
    init(departure4);




  }
  private void init(TrainDeparture departure) {
    System.out.println("Train Departure Details");
    System.out.println("Train Number: " + departure.getTrainNumber());
    System.out.println("Tracks: " + departure.getTracks());
    System.out.println("Destination: " + departure.getDestination());
    System.out.println("Departure Time: " + departure.getDepartureTime());
    System.out.println();

  }

}
