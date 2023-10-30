package midterm.OperatorPrecedence;

import midterm.MyStack.MyStack;
import midterm.MyStack.StackUnderflowException;

public class PostfixEval {

    MyStack<String> operandStack;
    String[] operators = {"*", "-", "+", "/", "^", "**", "(", ")"};


    public PostfixEval() {
        operandStack = new MyStack<>();
    }

    public void evaluate(String postfixExpression) throws StackUnderflowException, StackException {
        int operandStackShortener;
        String[] tokens = postfixExpression.split(" ");
        String operandStackString = "";
        String operand1 = "";
        String operand2 = "";
        System.out.printf("%-10s %-15s %-15s %-10s %-15s\n", "Symbol", "Operand 1", "Operator 2", "Value", "Operand Stack");
        for (String symbol : tokens) {
            if (!isOperator(symbol)) {
                operandStack.push(symbol);
                operandStackString += operandStack.peek();
                System.out.printf("%-10s %-15s %-15s %-10s %-15s\n", symbol, operand1, operand2, operandStack.peek(), operandStackString);
                operandStackString += ",";
            } else {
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
                System.out.printf("%-10s %-15s %-15s %-10s %-15s\n", symbol, operand1, operand2, operandStack.peek(), operandStackString);
                operandStackString += ",";
            }
        }
        System.out.println("\nValue of the evaluated postfix expression:\t" + operandStack.pop());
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
}