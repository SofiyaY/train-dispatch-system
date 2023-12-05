package printer;
import traindeparture.TrainDeparture;
import java.time.LocalTime;

/**
 * This class represents a Printer for the TrainDeparture Details.
 * It will handle the printing functionality for the TrainSchedule.
 */
public class TrainDeparturePrinter {

  /**
   * Prints the details of a train departure.
   * @param departure The train departure to display details for.
   */
  public void printTrainDepartureDetails(TrainDeparture departure) {
    System.out.println("Train Departure found:");
    System.out.println("Train Number: " + departure.getTrainNumber());
    System.out.println("Line: " + departure.getLine());
    System.out.println("Destination: " + departure.getDestination());
    System.out.println("Track Number: " + departure.getTrackNumber());
    System.out.println("Departure Time: " + departure.getDepartureTime());
    System.out.println("Delay: " + departure.getDelay());
    System.out.println();
  }

  /**
    * Formats LocalTime object into HH:mm format.
      *
      * @param time LocalTime object to format.
     * @return Formatted time as String.
      */
  private String formatTime(LocalTime time) {
    return String.format("%02d:%02d", time.getHour(), time.getMinute());
  }

}
