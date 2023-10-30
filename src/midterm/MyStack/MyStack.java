package midterm.MyStack;

public class MyStack<T> implements MyStackInterface<T> {
    private Node<T> top;
    private int count;

    public MyStack() {
        top = null;
        count = 0;
    }

    public void push(T item) {
        Node<T> newNode = new Node<T>(item, null);
        if (isEmpty()) {
            top = newNode;
        } else {
            newNode.setNext(top);
            top = newNode;
        }
        count += 1;
        return;
    }

    public T pop() throws StackUnderflowException {
        T topElement = null;
        if (isEmpty())
            throw new StackUnderflowException("Stack is empty");
        else {
            topElement = top.getDatum();
            if (count == 1) {
                top = null;
            } else {
                top = top.getNext();
            }
            count -= 1;
        }
        return topElement;
    }

    public T peek() throws StackUnderflowException {
        T topElement = null;
        if (isEmpty())
            throw new StackUnderflowException("Stack is empty");
        else {
            topElement = top.getDatum();
        }
        return topElement;
    }


    public int size() {
        return count;
    }


    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        Node<T> current = top;
        while (current != null) {
            result.append(current.getDatum()).append(" ");
            current = current.getNext();
        }
        return result.toString();
    }


}