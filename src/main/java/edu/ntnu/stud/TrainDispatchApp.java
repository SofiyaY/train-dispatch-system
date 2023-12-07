package edu.ntnu.stud;

import trainregister.TrainRegisterUI;

/**
 * This is the main class for the train dispatch application.
 *
 * @author Sofiya Yasim Ibrahim Ali
 * @version 1.0 24. November 2023
 */
public class TrainDispatchApp {

  /**
   * The main method for the train dispatch application.
   * This method starts the train schedule app.
   * @param args The command line arguments.
   */
  public static void main(String[] args) {
    TrainRegisterUI trainScheduleUI = new TrainRegisterUI();
    trainScheduleUI.start();

  }

}