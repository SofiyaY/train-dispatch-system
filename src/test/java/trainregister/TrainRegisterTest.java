package trainregister;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import traindeparture.TrainDeparture;

/**
 * The TrainRegisterTest class tests the methods in the TrainRegister class.
 * @author Sofiya Yasim Ibrahim Ali
 * @version 1.0
 * @since 06.10.2023
 */


class TrainRegisterTest {

  /**
   * The trainRegister object is used to test the methods in the TrainRegister class.
   * The testDeparture object is used to test the methods in the TrainRegister class.
   */
  private TrainRegister trainRegister;
  private TrainDeparture testDeparture;

  /**
   * This method is called before each test.
   * It creates a new TrainRegister object.
   * LocalTime is used to set the departure time and delay.
   */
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
    // Adds a train departure to the train register.
    trainRegister.addTrainDeparture(testDeparture);
    int trackNumber = 2;

    // Checks if the departure with train number 3 does not exist before assigning track number.
    TrainDeparture departure = trainRegister.searchByTrainNumber(3);
    assertEquals(null, departure);

    // Assigns a track number to a train departure with train number 3.
    trainRegister.assignTrackToDeparture(3, trackNumber);

    // Confirmes that the track number was not assigned to the train departure with train number 3.
    departure = trainRegister.searchByTrainNumber(3);
    assertEquals(null, departure);
  }

  /**
   * This method tests if the addDelayToDeparture method adds the correct delay to the train departure.
   */
  @Test
  void addDelayToDeparturePositive() {
    // Adds a train departure to the train register.
    trainRegister.addTrainDeparture(testDeparture);
    LocalTime additionalDelay = LocalTime.of(0, 5);

    // Gets the train departure with train number 2 and verifies that it exists.
    TrainDeparture departure = trainRegister.searchByTrainNumber(2);
    assertNotNull(departure);

    // Adds a delay to the train departure with train number 2 and checks if it matches the expected delay.
    trainRegister.addDelayToDeparture(2, additionalDelay);
    departure = trainRegister.searchByTrainNumber(2);
    assertNotEquals(null,departure);
  }

  /**
   * This method tests if the addDelayToDeparture method does not add the correct delay to the train departure.
   */
  @Test
  void addDelayToDepartureNegative() {
    // Adds a train departure to the train register.
    trainRegister.addTrainDeparture(testDeparture);
    LocalTime additionalDelay = LocalTime.of(0, 5);

    // Checks if the departure with train number 3 does not exist before adding delay-
    TrainDeparture departure = trainRegister.searchByTrainNumber(3);
    assertNull(departure);

    // Adds a delay to a departure with train number 3 and verifies that it does not exist.
    trainRegister.addDelayToDeparture(3, additionalDelay);
    departure = trainRegister.searchByTrainNumber(3);
    assertEquals(null, departure);
  }

}