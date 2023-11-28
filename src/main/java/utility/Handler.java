package utility;
import java.util.Scanner;


  public class Handler
  {


    /**
     * Leser en streng fra brukeren med angit t meldingstype.
     *
     * @param typeOfInput Typen input (for eksempel "fornavn").
     * @return Den leste strengen.
     */
    public String inputString(String typeOfInput){
      Scanner inputReader = new Scanner(System.in);
      String inputString = "";
      boolean flag = false;
      while (!flag) {
        System.out.println("Please input the " + typeOfInput + " ::");
        if(!inputReader.hasNextInt()) {
          inputString = inputReader.nextLine();
          flag = true;
        }
        else
        {
          System.out.println("Please enter a string!");
          inputReader.next();
        }
      }
      return inputString;
    }
    /**
     * Leser et heltall fra brukeren med angitt meldingstype.
     *
     * @param typeOfInput Typen input (for eksempel "telefonnummer").
     * @return Det leste heltallet.
     */
    public int inputInteger(String typeOfInput){
      Scanner inputReader = new Scanner(System.in);
      int inputInteger = 0;
      boolean flag = false;
      while (!flag) {
        System.out.println("Please input the " + typeOfInput + " ::");
        if (inputReader.hasNextInt()){
          inputInteger = inputReader.nextInt();
          flag = true;
        }
        else {
          System.out.println("Please enter an integer!");
          inputReader.next();
        }
      }
      return inputInteger;
    }
  }

