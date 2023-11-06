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
        postfixTable = new StringBuilder();
    }

    public void evaluate(String postfixExpression) throws StackUnderflowException, StackException {
        // Split the postfix expression into tokens
        String[] tokens = postfixExpression.split(" ");

        // Initialize the postfixTable for displaying the evaluation steps
        postfixTable = new StringBuilder();
        postfixTable.append(String.format("%-10s %-20s %-20s %-10s %-10s\n", "Symbol", "Operand 1", "Operator 2", "Value", "Operand Stack"));
        for (String symbol : tokens) {
            if (!isOperator(symbol)) {
                // If it's not an operator, push it onto the operand stack
                operandStack.push(symbol);
                postfixTable.append(String.format("%-10s %-20s %-20s %-10s %-10s\n",
                        symbol, "", "", "", operandStack.peek()));
            } else {
                if (operandStack.size() < 2) {
                    // Not enough operands for the current operator
                    throw new StackException("Not enough operands for operator: " + symbol);
                }
                // Pop two operands, evaluate, and push the result back onto the stack
                String operand2 = operandStack.pop();
                String operand1 = operandStack.pop();
                String result = equate(operand1, operand2, symbol);
                operandStack.push(result);
                postfixTable.append(String.format("%-10s %-20s %-20s %-10s %-10s\n",
                        symbol, operand1, operand2, result, operandStack.toString()));
            }
        }

        if (operandStack.size() != 1) {
            // If there are more than one value on the operand stack, it's an invalid expression
            throw new StackException("Invalid postfix expression: " + postfixExpression);
        }

        postfixTable.append("\nValue of the evaluated postfix expression:\t" + operandStack.peek());
        postfixEvaluate.setText(postfixTable.toString());
        System.out.println(postfixTable.toString());
    }

    private boolean isNumeric(String str) {
        try {
            // Check if the string is a valid number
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
                // Invalid operator
                throw new StackException("Unexpected value: " + operator);
        }
        // Format the result to two decimal places
        return String.format("%.2f", result);
    }

    private boolean isOperator(String token) {
        for (String i : operators) {
            // Check if the token is an operator
            if (token.equalsIgnoreCase(i))
                return true;
        }
        return false;
    }

    public String getPostfixTable() {
        return postfixTable.toString();
    }
}