package traindeparture;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalTime;

class TrainDepartureTest {
  TrainDeparture trainDepartureTest;

  @BeforeEach
  void setUp() {
    LocalTime departureTime = LocalTime.of(12, 0);
    LocalTime delay = LocalTime.of(0, 15);
    trainDepartureTest = new TrainDeparture(2, "Platform 1", "Madrid", departureTime, delay);
  }

  @AfterEach
  void tearDown() {
  }

 @Test
  void getTrainNumber() {
    assertEquals(2, trainDepartureTest.getTrainNumber());
  }

  @Test
  void getTracks() {
    assertEquals("Platform 1", trainDepartureTest.getTracks());

  }

  @Test
  void getDestination() {
    assertEquals("Madrid", trainDepartureTest.getDestination());
  }

  @Test
  void getDepartureTime() {
    assertEquals(LocalTime.of(12, 0), trainDepartureTest.getDepartureTime());
  }
  @Test
  void NegativeGetTracks() {
    assertNotEquals("Platform 2", trainDepartureTest.getTracks());
  }
  @Test
  void NegativeGetDestination() {
    assertNotEquals("Paris", trainDepartureTest.getDestination());
  }

  @Test
  void NegativeGetDepartureTime() {
    assertNotEquals(LocalTime.of(13, 0), trainDepartureTest.getDepartureTime());
  }
  //Setters
  @Test
  void setTrainNumber() {
    trainDepartureTest.setTrainNumber(2);
    assertEquals(2, trainDepartureTest.getTrainNumber());
  }
  @Test
  void NegativeSetTrainNumber() {
    trainDepartureTest.setTrainNumber(2);
    assertNotEquals(3, trainDepartureTest.getTrainNumber());
  }
  @Test
  void setTracks() {
    trainDepartureTest.setTracks("Platform 2");
    assertEquals("Platform 2", trainDepartureTest.getTracks());
  }
  @Test
  void NegativeSetTracks() {
    trainDepartureTest.setTracks("Platform 2");
    assertNotEquals("Platform 1", trainDepartureTest.getTracks());
  }
  @Test
  void setDestination() {
    trainDepartureTest.setDestination("Paris");
    assertEquals("Paris", trainDepartureTest.getDestination());
  }
  @Test
  void NegativeSetDestination() {
    trainDepartureTest.setDestination("Paris");
    assertNotEquals("Madrid", trainDepartureTest.getDestination());
  }
  @Test
  void setDepartureTime() {
    trainDepartureTest.setDepartureTime(LocalTime.of(13, 0));
    assertEquals(LocalTime.of(13, 0), trainDepartureTest.getDepartureTime());
  }
  @Test
  void NegativeSetDepartureTime() {
    trainDepartureTest.setDepartureTime(LocalTime.of(13, 0));
    assertNotEquals(LocalTime.of(12, 0), trainDepartureTest.getDepartureTime());
  }
  // Test for setDelay
  @Test
  void setDelay() {
    LocalTime newDelay = LocalTime.of(0, 30); // Set a new delay of 30 minutes
    trainDepartureTest.setDelay(newDelay);
    assertEquals(newDelay, trainDepartureTest.getDelay());
  }

  @Test
  void NegativeSetDelay() {
    LocalTime originalDelay = LocalTime.of(0, 15); // Original delay is 15 minutes
    trainDepartureTest.setDelay(originalDelay);

    // Verify that the new delay is not equal to the original delay
    LocalTime newDelay = LocalTime.of(0, 30); // Set a new delay of 30 minutes
    trainDepartureTest.setDelay(newDelay);
    assertNotEquals(originalDelay, trainDepartureTest.getDelay());
  }


}