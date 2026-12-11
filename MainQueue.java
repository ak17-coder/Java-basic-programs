public class MainQueue
{
    public static void main(String[] args)
    {
        QueueUsingStacks q = new QueueUsingStacks();

        q.enque(10);
        q.enque(20);
        q.enque(30);
        q.enque(40);

        System.out.println("Popped " + q.deque());
        System.out.println("Popped " + q.deque());
        System.out.println("Popped " + q.deque());

        q.enque(50);
        q.enque(60);

        System.out.println("Popped " + q.deque());

        System.out.println("Peek " + q.peek());
    }
}
