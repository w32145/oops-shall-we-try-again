package org.example;

import java.util.Scanner;

public class App {
  static Scanner scanner = new Scanner(System.in);
  static Boolean exitFlag = false;
  public int defaultVal = 10;

  public int getInput() {
    System.out.print("Enter an int between 1 and 10. Enter \"d\" for default of 10 or \"e\" to exit: ");
    if (scanner.hasNextInt()) {
      return scanner.nextInt();
    } else if (scanner.hasNextLine()) {

      switch (scanner.nextLine()) {
        case "d":
          return defaultVal;
        case "e":
          exitFlag = true;
          return defaultVal;
      }

    }
    return -1;
  }

  public Boolean checkInput(int input) {
    if (input < 1 || input > 10) {
      System.out.println("Try again.\n");
      return false;
    }
    return true;
  }

  public static void main(String[] args) {
    App app = new App();

    int input = app.getInput();
    while (!app.checkInput(input) && !exitFlag) {
      input = app.getInput();
    }
    
    if (!exitFlag) {
    System.out.println("You entered: " + input);
    }
    scanner.close();
  }
}
