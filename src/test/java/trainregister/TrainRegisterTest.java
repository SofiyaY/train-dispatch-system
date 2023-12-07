package trainregister;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import traindeparture.TrainDeparture;

class TrainRegisterTest {
  private TrainRegister trainRegister;
  private TrainDeparture testDeparture;
  @BeforeEach
  void setUp() {
    trainRegister = new TrainRegister();
    LocalTime departureTime = LocalTime.of(12, 0);
    LocalTime delay = LocalTime.of(0, 15);
    testDeparture = new TrainDeparture(2, "L3", "Madrid", 1, departureTime, delay);
  }

  @AfterEach
  void tearDown() {
  }

  /**
   * This method tests if the addTrainDeparture method adds a train departure to the list of
   * train departures if there already exists a train departure with the same train number.
   */

  @Test
  void addTrainDeparturePositive() {
    trainRegister.addTrainDeparture(testDeparture);
    TrainDeparture duplicatedDeparture = new TrainDeparture(2, "L3", "Madrid",
        1, LocalTime.of(12, 0), LocalTime.of(0, 15));
    trainRegister.addTrainDeparture(duplicatedDeparture);

    List<TrainDeparture> departures = trainRegister.searchByDestination("Madrid");
    assertEquals(1, departures.size());
  }

  /**
   * This method tests if the addTrainDeparture method does not add a train departure to the list of
   * train departures if there already exists a train departure with the same train number.
   *
   */
  @Test
  void addTrainDepartureNegative() {
    trainRegister.addTrainDeparture(testDeparture);
    TrainDeparture duplicatedDeparture = new TrainDeparture(2, "L3", "Madrid",
        1, LocalTime.of(12, 0), LocalTime.of(0, 15));
    trainRegister.addTrainDeparture(duplicatedDeparture);

    List<TrainDeparture> departures = trainRegister.searchByDestination("Madrid");
    assertNotEquals(2, departures.size());
  }

  /**
   * This method tests if the searchByTrainNumber method returns the correct train departure
   */
  @Test
  void searchByTrainNumberPositive() {
    trainRegister.addTrainDeparture(testDeparture);
    assertEquals(testDeparture, trainRegister.searchByTrainNumber(2));
  }

  /**
   * This method tests if the searchByTrainNumber method does not return the correct train departure
   */

  @Test
  void searchByTrainNumberNegative() {
    trainRegister.addTrainDeparture(testDeparture);
    assertNotEquals(testDeparture, trainRegister.searchByTrainNumber(3));
  }

  @Test
  void searchByDestination() {
  }

  @Test
  void removeDeparturesBeforeTime() {
  }

  @Test
  void getSortedTrainDepartures() {
  }

  @Test
  void assignTrackToDeparture() {
  }

  @Test
  void addDelayToDeparture() {
  }
}