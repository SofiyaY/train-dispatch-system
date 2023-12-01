package edu.ntnu.stud;

import trainschedule.TrainSchedule;

import java.util.Scanner;
import trainschedule.TrainScheduleUI;
import traindeparture.TrainDepartureUI;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {

  public static void main(String[] args) {
    // TrainDepartureUI trainDepartureUI = new TrainDepartureUI();
    //trainDepartureUI.start();
   // Scanner scanner = new Scanner(System.in);
    TrainScheduleUI trainScheduleUI = new TrainScheduleUI();
    trainScheduleUI.start();


  }

}