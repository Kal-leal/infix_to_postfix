package midterm.OperatorPrecedence;

import midterm.MyStack.MyStack;
import midterm.MyStack.StackUnderflowException;

import javax.swing.*;

public class PostfixEval {

    private JTextArea postfixEvaluate;
    private StringBuilder postfixTable;

    MyStack<String> operandStack;
    String[] operators = {"*", "-", "+", "/", "^", "**", "(", ")"};


    public PostfixEval(JTextArea displayTable) {
        this.postfixEvaluate = displayTable;
        operandStack = new MyStack<>();
        postfixTable = new StringBuilder(); // Initialize the evaluation table
    }

    public void evaluate(String postfixExpression) throws StackUnderflowException, StackException {
        int operandStackShortener;
        String[] tokens = postfixExpression.split(" ");
        String operandStackString = "";
        String operand1 = "";
        String operand2 = "";

        postfixTable = new StringBuilder(); // Initialize the evaluation table

        postfixTable.append(String.format("%-10s %-25s %-25s %-10s %-20s\n", "Symbol", "Postfix Expression", "Operator Stack", "Value", "Operand Stack"));

        for (String symbol : tokens) {
            if (!isOperator(symbol)) {
                if (isNumeric(symbol)) {
                    operandStack.push(symbol);
                    operandStackString += symbol;
                    postfixTable.append(String.format("%-10s %-25s %-25s %-10s %-20s\n", symbol, postfixExpression, operandStackString, "", operandStackString));
                } else {
                    // Handle the case of an invalid operand (non-numeric)
                    JOptionPane.showMessageDialog(postfixEvaluate, "Invalid operand encountered: " + symbol, "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Exit the method
                }
            } else {
                if (operandStack.size() < 2) {
                    throw new StackException("Not enough operands for operator: " + symbol);
                }

                operandStackShortener = 4;
                operand2 = operandStack.pop();
                operand1 = operandStack.pop();
                operandStack.push(equate(operand1, operand2, symbol));
                if (operand1.length() != 1) {
                    operandStackShortener += operand1.length() - 1;
                } else if (operand2.length() != 1) {
                    operandStackShortener += operand2.length() - 1;
                }
                operandStackString = operandStackString.substring(0, operandStackString.length() - operandStackShortener);
                operandStackString += operandStack.peek();
                postfixTable.append(String.format("%-10s %-25s %-25s %-10s %-20s\n", symbol, postfixExpression, operandStackString, operandStack.peek(), operandStackString));
            }
        }

        if (operandStack.size() != 1) {
            throw new StackException("Invalid postfix expression: " + postfixExpression);
        }

        postfixTable.append(String.format("\nValue of the evaluated postfix expression:\t" + operandStack.peek()));
        postfixEvaluate.setText(postfixTable.toString());
        System.out.println(postfixTable.toString());
    }

    private boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }



    private String equate(String operand1, String operand2, String operator) throws StackException {
        double operand1Value = Double.parseDouble(operand1);
        double operand2Value = Double.parseDouble(operand2);
        double result;
        switch (operator) {
            case "+":
                result = operand1Value + operand2Value;
                break;
            case "-":
                result = operand1Value - operand2Value;
                break;
            case "*":
                result = operand1Value * operand2Value;
                break;
            case "/":
                result = operand1Value / operand2Value;
                break;
            case "^":
                result = Math.pow(operand1Value, operand2Value);
                break;
            case "**":
                result = Math.pow(operand1Value, operand2Value);
                break;
            default:
                throw new StackException("Unexpected value: " + operator);
        }
        return (int) result + "";
    }

    private boolean isOperator(String token) {
        for (String i : operators) {
            if (token.equalsIgnoreCase(i))
                return true;
        }
        return false;
    }

    public String getPostfixTable() {
        return postfixTable.toString();
    }
}