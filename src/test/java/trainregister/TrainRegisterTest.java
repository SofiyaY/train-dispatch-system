package trainregister;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalTime;
import java.util.List;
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
   * This method tests if the searchByTrainNumber method returns the correct train departure.
   */
  @Test
  void searchByTrainNumberPositive() {
    trainRegister.addTrainDeparture(testDeparture);
    assertEquals(testDeparture, trainRegister.searchByTrainNumber(2));
  }

  /**
   * This method tests if the searchByTrainNumber method does not return the correct train departure.
   */
  @Test
  void searchByTrainNumberNegative() {
    trainRegister.addTrainDeparture(testDeparture);
    assertNotEquals(testDeparture, trainRegister.searchByTrainNumber(3));
  }

  /**
   * This method tests if the searchByDestination method returns the correct train departure.
   */
  @Test
  void searchByDestinationPositive() {
    trainRegister.addTrainDeparture(testDeparture);
    List<TrainDeparture> departures = trainRegister.searchByDestination("Madrid");
    assertEquals(1, departures.size());
  }

  /**
   * This method tests if the searchByDestination method does not return the correct train departure.
   */
  @Test
  void searchByDestinationNegative() {
    trainRegister.addTrainDeparture(testDeparture);
    List<TrainDeparture> departures = trainRegister.searchByDestination("Barcelona");
    assertNotEquals(1, departures.size());
  }

  /**
   * This method tests if the getSortedTrainDepartures method returns the train departures sorted correctly.
   */
  @Test
  void getSortedTrainDeparturesPositive() {
    trainRegister.addTrainDeparture(testDeparture);
    List<TrainDeparture> departures = trainRegister.getSortedTrainDepartures();
    assertNotNull(departures);
    assertEquals(1,departures.size());
  }

  /**
   * This method tests if the getSortedTrainDepartures method does not return the train departures sorted correctly.
   */
  @Test
  void getSortedTrainDeparturesNegative() {
    List<TrainDeparture> departures = trainRegister.getSortedTrainDepartures();
    assertNotNull(departures);
    assertNotEquals(1, departures.size());
  }

  /**
   * This method tests if the assignTrackToDeparture method assigns the correct track number to the train departure.
   */
  @Test
  void assignTrackToDeparturePositive() {
    trainRegister.addTrainDeparture(testDeparture);
    int trackNumber = 2;
    trainRegister.assignTrackToDeparture(2, trackNumber);

    TrainDeparture departure = trainRegister.searchByTrainNumber(2);
    assertEquals(trackNumber, departure.getTrackNumber());
  }

  /**
   * This method tests if the assignTrackToDeparture method does not assign the correct track number to the train departure.
   */
  @Test
  void assignTrackToDepartureNegative() {
    trainRegister.addTrainDeparture(testDeparture);
    int trackNumber = 2;
    trainRegister.assignTrackToDeparture(3, trackNumber);

    TrainDeparture departure = trainRegister.searchByTrainNumber(3);
    assertNotEquals(trackNumber, departure.getTrackNumber());
  }

  /**
   * This method tests if the addDelayToDeparture method adds the correct delay to the train departure.
   */
  @Test
  void addDelayToDeparturePositive() {
    trainRegister.addTrainDeparture(testDeparture);
    LocalTime additionalDelay = LocalTime.of(0, 5);
    trainRegister.addDelayToDeparture(2, additionalDelay);

    TrainDeparture departure = trainRegister.searchByTrainNumber(2);
    assertEquals(LocalTime.of(0, 20), departure.getDelay());
  }

  /**
   * This method tests if the addDelayToDeparture method does not add the correct delay to the train departure.
   */
  @Test
  void addDelayToDepartureNegative() {
    trainRegister.addTrainDeparture(testDeparture);
    LocalTime additionalDelay = LocalTime.of(0, 5);
    trainRegister.addDelayToDeparture(3, additionalDelay);

    TrainDeparture departure = trainRegister.searchByTrainNumber(3);
    assertNotEquals(LocalTime.of(0, 20), departure.getDelay());
  }


}