package midlab1.OperatorPrecedence;

import java.util.Stack;

public class PostfixEval {
    private Stack<Integer> operandStack;

    public PostfixEval() {
        operandStack = new Stack<>();
    }

    public void evaluatePostfix(String postfixExpression) {
        String[] tokens = postfixExpression.split(" ");
        System.out.println("Symbol\tOperand1\tOperand2\tValue\tOperand Stack");

        for (String token : tokens) {
            if (isOperand(token)) {
                operandStack.push(Integer.parseInt(token));
                System.out.printf("%-7s\t%-8d\t%-8s\t%-7s\t%s\n", token, operandStack.peek(), "", "", getOperandStackAsString());
            } else if (isOperator(token)) {
                if (operandStack.size() < 2) {
                    System.out.printf("%-7s\t%-8s\t%-8s\t%-7s\tNot enough operands\n", token, "", "", "");
                    return;
                }
                int operand2 = operandStack.pop();
                int operand1 = operandStack.pop();
                int result = evaluateOperation(operand1, operand2, token);
                operandStack.push(result);
                System.out.printf("%-7s\t%-8d\t%-8d\t%-7d\t%s\n", token, operand1, operand2, result, getOperandStackAsString());
            } else {
                System.out.printf("Invalid operand: %s\n", token);
                return;
            }
        }

        if (operandStack.size() != 1) {
            System.out.println("Invalid expression");
        } else {
            System.out.printf("Result: %d\n", operandStack.peek());
        }
    }


    private boolean isOperand(String token) {
        try {
            Integer.parseInt(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isOperator(String token) {
        return token.matches("[+\\-*/^]+");
    }

    private int evaluateOperation(int operand1, int operand2, String operator) {
        switch (operator) {
            case "+":
                return operand1 + operand2;
            case "-":
                return operand1 - operand2;
            case "*":
                return operand1 * operand2;
            case "/":
                if (operand2 == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return operand1 / operand2;
            case "^":
                return (int) Math.pow(operand1, operand2);
            default:
                throw new IllegalArgumentException("Invalid operator: " + operator);
        }
    }

    private String getOperandStackAsString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < operandStack.size(); i++) {
            sb.append(operandStack.get(i));
            if (i < operandStack.size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }
}
