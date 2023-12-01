package traindeparture;

import java.time.LocalTime;
import trainschedule.TrainSchedule;

/**
 * This class initializes the existing train departures and adds them to the train schedule.
 * It is used to demonstrate the functionality of the train schedule.
 */
public class TrainDepartureUI {

  /**
   * Initializes the train departures and adds them to the train schedule.
   * @param trainSchedule
   */
  public void initializeAndAddDepartures(TrainSchedule trainSchedule) {
    TrainDeparture departure1 = new TrainDeparture(1, "Platform 1", "Oslo", "S3456", LocalTime.of(12, 0), LocalTime.of(0, 15));
    TrainDeparture departure2 = new TrainDeparture(2, "Platform 2", "Trondheim", "S3457", LocalTime.of(13, 0), LocalTime.of(0, 15));
    TrainDeparture departure3 = new TrainDeparture(3, "Platform 3", "Bergen", "S3458", LocalTime.of(14, 0), LocalTime.of(0, 15));
    TrainDeparture departure4 = new TrainDeparture(4, "Platform 4", "Stavanger", "S3459", LocalTime.of(15, 0), LocalTime.of(0, 15));

    addDeparture(trainSchedule, departure1);
    addDeparture(trainSchedule, departure2);
    addDeparture(trainSchedule, departure3);
    addDeparture(trainSchedule, departure4);
  }

  /**
   * Adds a train departure to the list of train departures.
   * If a train departure with the same train number already exists, it will not be added.
   * @param trainSchedule
   * @param departure
   */
  private void addDeparture(TrainSchedule trainSchedule, TrainDeparture departure) {
    trainSchedule.addTrainDeparture(departure);
  }
}