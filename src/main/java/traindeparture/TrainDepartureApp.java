package traindeparture;

import trainschedule.TrainSchedule;

import java.util.Scanner;
public class TrainDepartureApp {
  public static void main(String[] args) {
    // TrainDepartureUI trainDepartureUI = new TrainDepartureUI();
    //trainDepartureUI.start();
    TrainSchedule trainSchedule = new TrainSchedule();
    Scanner scanner = new Scanner(System.in);
    trainSchedule.showMenu();

  }

}
