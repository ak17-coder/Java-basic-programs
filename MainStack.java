public class MainStack
{
    public static void main(String[] args)
    {
        StackImplementation stack = new StackImplementation(5);

        System.out.println(stack.isEmpty());

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(50);


        stack.display();

        stack.peek();

        System.out.println(stack.pop());
        stack.pop();

        System.out.println(stack.isEmpty());

        stack.display();

        stack.pop();

        stack.display();

        System.out.println(stack.isEmpty());
    }
}
