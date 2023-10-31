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
    trainDepartureTest = new TrainDeparture(2, "Platform 1", "Madrid", LocalTime.of(12, 0));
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
  /*@Test
  void  NegativeGetTrainNumber() {
    assertNotEquals("1234", trainDepartureTest.getTrainNumber());
  }*/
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
  void setTrainNumber_ValidNumber() {
    TrainDeparture trainDepartureTest = new TrainDeparture(2, "Platform 1", "Madrid", LocalTime.of(12, 0));
    trainDepartureTest.setTrainNumber(3);
    assertEquals(3, trainDepartureTest.getTrainNumber());
  }

  @Test
  void setTrainNumber_InvalidNumber() {
    TrainDeparture trainDepartureTest = new TrainDeparture(2, "Platform 1", "Madrid", LocalTime.of(12, 0));
    trainDepartureTest.setTrainNumber(2); // Existing train number
    assertFalse(trainDepartureTest.getIsValid());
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
}