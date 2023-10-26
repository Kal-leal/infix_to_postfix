package midterm;

import midterm.MyStack.StackUnderflowException;

import java.util.*;

import static midterm.OperatorPrecedence.InfixToPostfix.toPostfix;


public class Main {
    public static void main(String[] args) throws StackUnderflowException {

        displayMenu();
        userInput();
        choice();

    }

    static Scanner userInput = new Scanner(System.in);
    static int userChoice = 0;

    public static void displayMenu() throws StackUnderflowException {

        System.out.println("==========----Menu----==========");
        System.out.println("| 1) Infix to Postfix          |");
        System.out.println("| 2) Postfix Evaluation        |");
        System.out.println("| 3) Exit                      |");
        System.out.println("================================");
        System.out.print("Enter your choice: ");


    }

    public static void choice() throws StackUnderflowException {
        do {
            switch (userChoice) {
                case 1:
                    System.out.println("=====----Infix to Postfix----=====");
                    String infix = null;
                    System.out.print("\n Enter the infix expression you want to convert: ");
                    infix = userInput.next();
                    System.out.println("Postfix expression for the given infix is : " + toPostfix(infix));
                    loopCheck();
                    break;
                case 2:
                    System.out.println("=====----Postfix Evaluation----=====");
                    break;
                case 3:
                    System.out.println("Exiting the program...");
                default:
                    System.out.println("Invalid Input.");
            }

        } while (userChoice != 3);
    }


    public static void userInput() {

        try {
            userChoice = userInput.nextInt();
        } catch (InputMismatchException e) {
            e.printStackTrace();
        }
    }

    public static void loopCheck() throws StackUnderflowException {
        System.out.println("\n==========----Menu----==========");
        System.out.println("\n| 1) Input another Infix       |");
        System.out.println("\n| 2) Return                    |");
        System.out.println("\n================================");
        int userChoice = userInput.nextInt();

        if (userChoice == 1){
            choice();
        }if (userChoice == 2){
            return;
        } else {
            System.out.println("Please input 1-2 only!");
        }

    }

}


