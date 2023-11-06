
package midterm;

import midterm.MyStack.StackUnderflowException;
import midterm.OperatorPrecedence.PostfixEval;
import midterm.OperatorPrecedence.StackException;

import static midterm.OperatorPrecedence.InfixToPostfix.toPostfix;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static Scanner userInput = new Scanner(System.in);

    public static void main(String[] args) throws StackUnderflowException, StackException {
        int userChoice;
        do {
            displayMenu();
            userChoice = getUserChoice();

            switch (userChoice) {
                case 1:
                    convertInfixToPostfix();
                    break;
                case 2:
                    postfixEvaluator();
                    break;
                case 3:
                    System.out.println("Exiting the program...");
                    break;
                default:
                    System.out.println("Invalid Input. Please choose 1, 2, or 3.");
            }
        } while (userChoice != 3);
    }

    public static void displayMenu() {
        System.out.println("==========----Menu----==========");
        System.out.println("| 1) Infix to Postfix          |");
        System.out.println("| 2) Postfix Evaluation        |");
        System.out.println("| 3) Exit                      |");
        System.out.println("================================");
    }

    public static int getUserChoice() {
        int choice;
        while (true) {
            System.out.print("Enter your choice: ");
            try {
                choice = userInput.nextInt();
                if (choice >= 1 && choice <= 3) {
                    return choice;
                } else {
                    System.out.println("Invalid Input. Please choose 1, 2, or 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid Input. Please choose 1, 2, or 3.");
                userInput.nextLine(); // Consume the invalid input
            }
        }
    }

    public static void convertInfixToPostfix() throws StackUnderflowException {
        System.out.println("\n======----Infix to Postfix----======");
        String infix;
        System.out.print("Enter the infix expression you want to convert: ");
        userInput.nextLine(); // Consume the newline character from the previous input
        infix = userInput.nextLine();

        if (infix.contains(" ")) {
            System.out.println("Error: Input should not have spaces.");
        } else {
            String postfixExpression = toPostfix(infix);
            System.out.println("\n -> Postfix expression for the given infix is : " + postfixExpression);
        }
        System.out.println();
    }

    public static void postfixEvaluator() throws StackUnderflowException, StackException {
        System.out.println("=====----Postfix Evaluation----=====");
        String postfixExpression;
        System.out.print("Enter the postfix expression you want to evaluate: ");
        userInput.nextLine(); // Consume the newline character from the previous input
        postfixExpression = userInput.nextLine();

        // Create an instance of javax.swing.JTextArea if needed
        javax.swing.JTextArea textArea = new javax.swing.JTextArea();

        // Create an instance of PostfixEval with the javax.swing.JTextArea
        PostfixEval postfixEvaluator = new PostfixEval(textArea);
        try {
            // Call the evaluate method to perform postfix evaluation
            postfixEvaluator.evaluate(postfixExpression);
        } catch (StackException e) {
            System.out.println("Error during postfix evaluation: " + e.getMessage());
        }
    }
}





