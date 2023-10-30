package midterm.OperatorPrecedence;
import midterm.MyStack.MyStack;
import midterm.MyStack.StackUnderflowException;

public class InfixToPostfix {
    static MyStack operators = new MyStack();
    public static String infix = null;




    public static String toPostfix(String infix) throws StackUnderflowException
//converts an infix expression to postfix
    {
        char symbol;
        String postfix = "";
        String operatorStack = ""; // Store the operator stack for the table
        System.out.println("\n--------------------------------------------------------------------");
        System.out.printf("%-20s %-30s %-30s\n", "| Symbol", "Postfix Expression", "Operator Stack |");
        System.out.println("--------------------------------------------------------------------");

        for (int i = 0; i < infix.length(); ++i)
//while there is input to be read
        {
            symbol = infix.charAt(i);
//if it's an operand, add it to the string
            if (Character.isLetter(symbol))
                postfix = postfix + symbol;
            else if (symbol == '(')
//push (
            {
                operators.push(symbol);
            } else if (symbol == ')')
//push everything back to (
            {
                while ((Character)operators.peek() != '(') {
                    postfix = postfix + operators.pop();
                }
                operators.pop();        //remove '('
            } else
//print operators occurring before it that have greater precedence
            {
                while (!operators.isEmpty() && !((Character)operators.peek() == '(') && prec(symbol) <= prec((Character) operators.peek()))
                    postfix = postfix + operators.pop();
                operators.push(symbol);
            }
            operatorStack = operators.toString(); // Get the operator stack as a string
            operatorStack = operatorStack.replaceAll("[\\[\\],]", ""); // Remove brackets and commas

            System.out.printf("%-25s %-30s %-30s\n", symbol, postfix, operatorStack);

        }
        while (!operators.isEmpty())
            postfix = postfix + operators.pop();
        return postfix;
    }

    static int prec(char x) {
        if (x == '+' || x == '-') {
            return 1;
        }

        if (x == '*' || x == '/' || x == '%') {
            return 2;
        }

        return 0;
    }
}