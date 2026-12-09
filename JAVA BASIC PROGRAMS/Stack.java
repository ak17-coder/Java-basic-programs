
public class Stack<T> {

    private int size;
    private int top;
    private Object stack[];

    Stack(int size) {
        this.size = size;
        top = -1;
        this.stack = new Object[size];
    }

    // isEmpty()
    boolean isEmpty() {
        return top == -1;
    }

    // isFull()
    boolean isFull() {
        return top == size - 1;
    }

    // push()
    void push(T value) {
        if (isFull()) {
            System.out.println("Stack is full");
            return;
        }

        top++;
        stack[top] = value;

        System.out.println(value + "is inserted in " + top);

    }

    // pop()
    T pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        T value = (T) stack[top];
        top--;
        return (T) value;
    }

    // stackTop()
    int stackTop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;

        }
        return stack[top];
    }

    // peek()
    T peek(int position) {
        int index = top - position + 1;
        if (index < 0 || index > top) {
            System.out.println("");
            return -1;

        }

        return (T) this.stack[top];
    }

    // display()
    void display() {
        if (isEmpty()) {
            System.out.println("stack is empty");
            return;
        }

        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
    }
}
