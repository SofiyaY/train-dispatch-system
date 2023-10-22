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
    trainDepartureTest = new TrainDeparture("123", "Platform 1", "Madrid", LocalTime.of(12, 0));
  }

  @AfterEach
  void tearDown() {
  }

  @Test
  void getTrainNumber() {
    assertEquals("123", trainDepartureTest.getTrainNumber());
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
}