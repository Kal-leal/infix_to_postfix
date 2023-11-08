package midlab1.MyStack;

public class StackUnderflowException extends Exception {
    public StackUnderflowException(String message) {
        super(message);
    }
}