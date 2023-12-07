package traindeparture;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import trainregister.TrainRegister;

/**
 * The TrainDepartureUITest class tests the TrainDepartureUI class.
 * This class tests the methods in the TrainDepartureUI class.
 *
 * @author Sofiya Yasim Ibrahim Ali
 * @version 1.0 24. November 2023
 */
class TrainDepartureInitializerTest {
  private TrainRegister trainSchedule;
  private TrainDepartureInitializer trainDepartureUI;
  @BeforeEach
  void setUp() {
    trainSchedule = new TrainRegister();
    trainDepartureUI = new TrainDepartureInitializer();
  }

  @AfterEach
  void tearDown() {
  }

  @Test
  void initializeAndAddDepartures() {
    trainDepartureUI.initializeAndAddDepartures(trainSchedule);

    List<TrainDeparture> departures = trainSchedule.getSortedTrainDepartures();

    /**
     * Check that the train departures with the train number 3012 is added.
     */
    TrainDeparture departure3012 = departures
        .stream()
        .filter(departure -> departure.getTrainNumber() == 3012)
        .findFirst()
        .orElse(null);
    assertNotNull(departure3012);
    assertEquals(3012, departure3012.getTrainNumber());

    /**
     * Check that the train departures with the train number 203 is added.
     */
    TrainDeparture departure203 = departures
        .stream()
        .filter(departure -> departure.getTrainNumber() == 203)
        .findFirst()
        .orElse(null);
    assertNotNull(departure203);
    assertEquals(203, departure203.getTrainNumber());

    /**
     * Check that the train departures with the train number 104 is added.
     */
    TrainDeparture departure104 = departures
        .stream()
        .filter(departure -> departure.getTrainNumber() == 104)
        .findFirst()
        .orElse(null);
    assertNotNull(departure104);
    assertEquals(104, departure104.getTrainNumber());

    /**
     * Check that the train departures with the train number 45 is added.
     */
    TrainDeparture departure45 = departures
        .stream()
        .filter(departure -> departure.getTrainNumber() == 45)
        .findFirst()
        .orElse(null);
    assertNotNull(departure45);
    assertEquals(45, departure45.getTrainNumber());

    /**
     * Check that the train departures with the train number 4000 is not added.
     * The train number 4000 should not be added, because it is not in the list of train departures.
     *
     */
    TrainDeparture departure4000 = departures
        .stream()
        .filter(departure -> departure.getTrainNumber() == 4000)
        .findFirst()
        .orElse(null);
    if (departure4000 != null) {
      assertNotEquals(4000, departure4000.getTrainNumber());
    }
  }
}