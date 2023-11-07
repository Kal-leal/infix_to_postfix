package midterm.OperatorPrecedence;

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

//
//package midterm.OperatorPrecedence;
//        import midterm.MyStack.MyStack;
//        import midterm.MyStack.StackUnderflowException;
//        import javax.swing.*;
//
//public class PostfixEval {
//
//    private JTextArea postfixEvaluate;
//    private StringBuilder postfixTable;
//
//    MyStack<String> operandStack;
//    String[] operators = {"*", "-", "+", "/", "^", "**", "(", ")"};
//
//    public PostfixEval(JTextArea displayTable) {
//        this.postfixEvaluate = displayTable;
//        operandStack = new MyStack<>();
//        postfixTable = new StringBuilder();
//    }
//
//    public void evaluate(String postfixExpression) throws StackUnderflowException, StackException {
//        String[] tokens = postfixExpression.split(" ");
//        postfixTable = new StringBuilder();
//        postfixTable.append(String.format("%-10s %-20s %-20s %-10s %-10s\n", "Symbol", "Operand 1", "Operator 2", "Value", "Operand Stack"));
//
//        for (String symbol : tokens) {
//            if (!isOperator(symbol)) {
//                operandStack.push(symbol);
//                postfixTable.append(String.format("%-10s %-20s %-20s %-10s %-10s\n",
//                        symbol, "", "", "", operandStack.peek()));
//            } else {
//                if (operandStack.size() < 2) {
//                    throw new StackException("Not enough operands for operator: " + symbol);
//                }
//                String operand2 = operandStack.pop();
//                String operand1 = operandStack.pop();
//                String result = equate(operand1, operand2, symbol);
//                operandStack.push(result);
//                postfixTable.append(String.format("%-10s %-20s %-20s %-10s %-10s\n",
//                        symbol, operand1, operand2, result, operandStack.toString()));
//            }
//        }
//
//        if (operandStack.size() != 1) {
//            throw new StackException("Invalid postfix expression: " + postfixExpression);
//        }
//
//        postfixTable.append("\nValue of the evaluated postfix expression:\t" + operandStack.peek());
//        postfixEvaluate.setText(postfixTable.toString());
//        System.out.println(postfixTable.toString());
//    }
//
//    private String equate(String operand1, String operand2, String operator) throws StackException {
//        double operand1Value = Double.parseDouble(operand1);
//        double operand2Value = Double.parseDouble(operand2);
//        double result;
//        switch (operator) {
//            case "+":
//                result = operand1Value + operand2Value;
//                break;
//            case "-":
//                result = operand1Value - operand2Value;
//                break;
//            case "*":
//                result = operand1Value * operand2Value;
//                break;
//            case "/":
//                result = operand1Value / operand2Value;
//                break;
//            case "^":
//                result = Math.pow(operand1Value, operand2Value);
//                break;
//            case "**":
//                result = Math.pow(operand1Value, operand2Value);
//                break;
//            default:
//                throw new StackException("Unexpected value: " + operator);
//        }
//        return String.format("%.2f", result);
//    }
//
//    private boolean isOperator(String token) {
//        for (String i : operators) {
//            if (token.equalsIgnoreCase(i))
//                return true;
//        }
//        return false;
//    }
//
//    public String getPostfixTable() {
//        return postfixTable.toString();
//    }
//}