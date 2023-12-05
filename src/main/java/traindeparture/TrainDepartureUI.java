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
   * @param trainSchedule The train schedule to add the train departures to.
   */
  public void initializeAndAddDepartures(TrainSchedule trainSchedule) {
    TrainDeparture departure1 = new TrainDeparture(3012, "L1", "Oslo",
        1, LocalTime.of(12, 0), LocalTime.of(0, 15));
    TrainDeparture departure2 = new TrainDeparture(203, "L2", "Trondheim", 2, LocalTime.of(13, 0), LocalTime.of(0, 15));
    TrainDeparture departure3 = new TrainDeparture(104, "L3", "Bergen", 3, LocalTime.of(14, 0), LocalTime.of(0, 15));
    TrainDeparture departure4 = new TrainDeparture(45, "L4", "Stavanger", 4, LocalTime.of(15, 0), LocalTime.of(0, 15));

    addDeparture(trainSchedule, departure1);
    addDeparture(trainSchedule, departure2);
    addDeparture(trainSchedule, departure3);
    addDeparture(trainSchedule, departure4);
  }

  /**
   * Adds a train departure to the list of train departures.
   * If a train departure with the same train number already exists, it will not be added.
   * @param trainSchedule The train schedule to add the train departure to.
   * @param departure The train departure to add.
   */
  private void addDeparture(TrainSchedule trainSchedule, TrainDeparture departure) {
    trainSchedule.addTrainDeparture(departure);
  }
}