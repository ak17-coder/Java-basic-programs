import java.util.ArrayList;

class StackImplementation
{
    ArrayList<Integer> stack = new ArrayList<>();
    private int size = 0;

    public StackImplementation(int size)
    {
        this.size = stack.size();
    }
    void push(int value)
    {
        if(stack.size() == this.size)
        {
            System.out.println("Stack is full");
            return;
        }
        stack.add(value);
    }

    int pop()
    {
        if(isEmpty())
            System.out.println("Stack is empty");

        int last = stack.getLast();
        stack.removeLast();

        return last;
    }

    int peek()
    {
        return stack.getLast();
    }

    boolean isEmpty()
    {
        if(stack.size() == 0)
            return true;
        return false;
    }

    boolean isFull()
    {
        if(stack.size() == size)
            return true;
        return false;
    }

    void display()
    {
        System.out.println(stack);
    }
}