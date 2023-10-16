package midterm;

import java.util.*;


public class Main {
    public static void main(String[] args) {

        displayMenu();

    }

    public static void displayMenu() {
        Scanner userInput = new Scanner(System.in);
        System.out.println("==========----Menu----==========");
        System.out.println("| 1) Infix to Postfix          |");
        System.out.println("| 2) Postfix to Infix          |");
        System.out.println("| 3) Exit                      |");
        System.out.println("================================");
        System.out.print("Enter your choice: ");

        int userChoice = 0;
        try {
            userChoice = userInput.nextInt();
        } catch(InputMismatchException e){
            e.printStackTrace();
        }

        switch (userChoice) {
            case 1:
                System.out.println("=====----Infix to Postfix----=====");
                break;
            case 2:
                System.out.println("=====----Postfix to Infix----=====");
                break;
            case 3:
                System.out.println("Exiting the program...");
            default:
                System.out.println("Invalid Input.");
        }
        System.out.println("push the ");
    }

}
