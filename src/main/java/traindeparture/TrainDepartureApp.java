package traindeparture;

import trainschedule.TrainSchedule;

import java.util.Scanner;
import trainschedule.TrainScheduleUI;

public class TrainDepartureApp {
  public static void main(String[] args) {
    // TrainDepartureUI trainDepartureUI = new TrainDepartureUI();
    //trainDepartureUI.start();
    Scanner scanner = new Scanner(System.in);
    TrainScheduleUI trainScheduleUI = new TrainScheduleUI();
    trainScheduleUI.displayMenu();

  }

}
