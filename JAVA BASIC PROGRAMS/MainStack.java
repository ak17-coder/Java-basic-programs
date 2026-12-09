public class MainStack
{
    public static void main(String[] args)
    {
        Stack stack = new Stack(5);

        System.out.println("Is empty?" + stack.isEmpty());

        System.out.println("Stack elements");

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        stack.display();

        System.out.println("Element is at position : " + stack.peek(1));
        System.out.println("Element is at position : " + stack.peek(2));
        System.out.println("Element is at position : " + stack.peek(3));
        System.out.println("Element is at position : " + stack.peek(4));
        System.out.println("Element is at position : " + stack.peek(5));

        System.out.println("");

        System.out.println("Deleted" + stack.pop());
        System.out.println("Deleted" + stack.pop());

        stack.display();

        System.out.println("Is empty?" + stack.isEmpty());
        System.out.println("Is full?" + stack.isFull());

    }
}
