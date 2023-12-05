package edu.ntnu.stud;

import trainschedule.TrainScheduleUI;

/**
 * This is the main class for the train dispatch application.
 */
public class TrainDispatchApp {

  /**
   * The main method for the train dispatch application.
   * This method starts the train schedule app.
   * @param args The command line arguments.
   */
  public static void main(String[] args) {
    TrainScheduleUI trainScheduleUI = new TrainScheduleUI();
    trainScheduleUI.start();

  }

}